package com.example.timetrip.domain.story.controller;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.story.dto.TimeslipRequestDTO;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.story.service.command.TimeslipCommandService;
import com.example.timetrip.domain.story.service.query.TimeslipQueryService;
import com.example.timetrip.domain.user.annotation.CurrentUser;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import com.example.timetrip.global.storage.ImageMediaTypeResolver;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Timeslip", description = "타임슬립 AR 카메라 API")
public class TimeslipController {

    private final TimeslipQueryService timeslipQueryService;
    private final TimeslipCommandService timeslipCommandService;

    @GetMapping("/spots/{spotId}/timeslip")
    @Operation(
            summary = "타임슬립 오버레이 조회",
            description = "AR 카메라 화면에 필요한 오버레이 이미지, 도감아이템, 오디오가이드를 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<TimeslipResponseDTO.TimeslipOverlayResponse> getTimeslipOverlay(
            @CurrentUser User user,
            @PathVariable Long spotId,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.TIMESLIP_OVERLAY_OK,
                timeslipQueryService.getTimeslipOverlay(user, spotId, month, resolveLanguage(user, language))
        );
    }

    @PostMapping(value = "/timeslip-photos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "타임슬립 사진 저장",
            description = "클라이언트에서 합성 완료한 최종 이미지를 저장합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<TimeslipResponseDTO.TimeslipPhotoSaveResponse> saveTimeslipPhoto(
            @CurrentUser User user,
            @RequestParam("storyId") Long storyId,
            @RequestParam("spotId") Long spotId,
            @RequestPart("photo") MultipartFile photo
    ) {
        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(storyId, spotId, photo);
        return ApiResponse.of(SuccessCode.TIMESLIP_PHOTO_SAVED, timeslipCommandService.save(user, request));
    }

    @GetMapping("/timeslip-photos/{timeslipPhotoId}/file")
    @Operation(
            summary = "타임슬립 사진 파일 조회",
            description = "저장된 타임슬립 사진 파일을 소유 유저만 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<Resource> getFile(@CurrentUser User user, @PathVariable Long timeslipPhotoId) {
        Resource resource = timeslipQueryService.getFile(user, timeslipPhotoId);
        return ResponseEntity.ok()
                .contentType(ImageMediaTypeResolver.resolve(resource.getFilename()))
                .body(resource);
    }

    @GetMapping("/spots/{spotId}/story")
    @Operation(summary = "스팟 현재 월스토리 조회", description = "해당 스팟에서 현재(또는 지정) 월에 노출되는 스토리 하나를 반환합니다.")
    public ApiResponse<TimeslipResponseDTO.SpotStoryResponse> getSpotStory(
            @PathVariable Long spotId,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.SPOT_STORY_OK,
                timeslipQueryService.getSpotStory(spotId, month, CollectionResponseDTO.normalizeLanguage(language))
        );
    }

    @GetMapping("/stories/{storyId}/audio-guide")
    @Operation(summary = "오디오가이드 조회", description = "지도 화면 오디오 버튼, AR카메라 언어 재선택 시 사용합니다.")
    public ApiResponse<TimeslipResponseDTO.AudioGuideResponse> getAudioGuide(
            @PathVariable Long storyId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.AUDIO_GUIDE_OK,
                timeslipQueryService.getAudioGuide(storyId, CollectionResponseDTO.normalizeLanguage(language))
        );
    }

    @GetMapping("/spots/{spotId}/audio-guide")
    @Operation(summary = "스팟 기본 오디오가이드 조회", description = "스팟의 NORMAL 스토리에 연결된 기본 오디오가이드를 조회합니다.")
    public ApiResponse<TimeslipResponseDTO.AudioGuideResponse> getNormalAudioGuide(
            @PathVariable Long spotId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.AUDIO_GUIDE_OK,
                timeslipQueryService.getNormalAudioGuideBySpotId(spotId, CollectionResponseDTO.normalizeLanguage(language))
        );
    }

    private String resolveLanguage(User user, String language) {
        if (language == null || language.isBlank()) {
            return CollectionResponseDTO.normalizeLanguage(user.getLanguage());
        }
        return CollectionResponseDTO.normalizeLanguage(language);
    }
}

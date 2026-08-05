package com.example.timetrip.domain.collage.controller;

import com.example.timetrip.domain.collage.dto.CollageRequestDTO;
import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.collage.exception.CollageErrorCode;
import com.example.timetrip.domain.collage.exception.CollageException;
import com.example.timetrip.domain.collage.service.command.CollageCommandService;
import com.example.timetrip.domain.collage.service.query.CollageQueryService;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.user.annotation.CurrentUser;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/collages")
@RequiredArgsConstructor
@Tag(name = "Collage", description = "부여 세컷 콜라주 API")
public class CollageController {

    private final CollageQueryService collageQueryService;
    private final CollageCommandService collageCommandService;

    @GetMapping("/selfie-photos")
    @Operation(
            summary = "콜라주용 셀카 사진 목록 조회",
            description = "콜라주 생성을 위해 선택 가능한 내 셀카 사진 목록을 조회합니다. 인물/유물(collectionItemId) 또는 장소(spotId)로 필터링할 수 있습니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.SelfiePhotoOptionListResponse> getSelfiePhotoOptions(
            @CurrentUser User user,
            @RequestParam(required = false) Long collectionItemId,
            @RequestParam(required = false) Long spotId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.COLLAGE_SELFIE_PHOTOS_OK,
                collageQueryService.getSelfiePhotoOptions(user, collectionItemId, spotId, resolveLanguage(user, language))
        );
    }

    @GetMapping("/frames")
    @Operation(
            summary = "콜라주 프레임 목록 조회",
            description = "콜라주 생성 시 선택 가능한 프레임 템플릿 목록을 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.FrameListResponse> getFrames() {
        return ApiResponse.of(SuccessCode.COLLAGE_FRAMES_OK, collageQueryService.getFrames());
    }

    @PostMapping("/frames")
    @Operation(
            summary = "콜라주 프레임 등록",
            description = "콜라주 생성 시 선택 가능한 프레임 템플릿을 등록합니다. 관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.FrameResponse> createFrame(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestBody CollageRequestDTO.FrameCreateRequest request
    ) {
        return ApiResponse.of(SuccessCode.FRAME_CREATED, collageCommandService.createFrame(adminKey, request));
    }

    @PostMapping
    @Operation(
            summary = "부여 세컷 콜라주 생성",
            description = "선택한 셀카 사진 3장으로 세로형 세컷 콜라주를 생성하고 저장합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.CollageCreateResponse> createCollage(
            @CurrentUser User user,
            @RequestBody CollageRequestDTO.CollageCreateRequest request
    ) {
        return ApiResponse.of(SuccessCode.COLLAGE_CREATED, collageCommandService.create(user, request));
    }

    @GetMapping
    @Operation(
            summary = "콜라주 목록 조회",
            description = "내가 저장한 콜라주 목록을 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.CollageListResponse> getCollages(@CurrentUser User user) {
        return ApiResponse.of(SuccessCode.COLLAGES_OK, collageQueryService.getCollages(user));
    }

    @GetMapping("/{collageId}")
    @Operation(
            summary = "콜라주 상세 조회",
            description = "특정 콜라주의 상세 정보를 소유 유저만 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollageResponseDTO.CollageDetailResponse> getCollageDetail(
            @CurrentUser User user,
            @PathVariable Long collageId
    ) {
        return ApiResponse.of(SuccessCode.COLLAGE_DETAIL_OK, collageQueryService.getCollageDetail(user, collageId));
    }

    @GetMapping("/{collageId}/file")
    @Operation(
            summary = "콜라주 이미지 파일 조회",
            description = "생성된 콜라주 이미지 파일을 소유 유저만 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<Resource> getFile(@CurrentUser User user, @PathVariable Long collageId) {
        Resource resource = collageQueryService.getFile(user, collageId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(resource);
    }

    @GetMapping("/{collageId}/download")
    @Operation(
            summary = "콜라주 이미지 다운로드",
            description = "생성된 콜라주 이미지를 다운로드용으로 조회합니다. 소유 유저만 가능하며 Content-Disposition: attachment로 응답합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<Resource> downloadFile(@CurrentUser User user, @PathVariable Long collageId) {
        Resource resource = collageQueryService.getFile(user, collageId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"collage-" + collageId + ".png\"")
                .body(resource);
    }

    private String resolveLanguage(User user, String language) {
        if (language == null || language.isBlank()) {
            return CollectionResponseDTO.normalizeLanguage(user.getLanguage());
        }
        if (!CollectionResponseDTO.isSupportedLanguage(language)) {
            throw new CollageException(CollageErrorCode.INVALID_COLLAGE_LANGUAGE);
        }
        return CollectionResponseDTO.normalizeLanguage(language);
    }
}

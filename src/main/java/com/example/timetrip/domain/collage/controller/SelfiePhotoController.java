package com.example.timetrip.domain.collage.controller;

import com.example.timetrip.domain.collage.dto.SelfiePhotoRequestDTO;
import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.collage.service.command.SelfiePhotoCommandService;
import com.example.timetrip.domain.collage.service.query.SelfiePhotoQueryService;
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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/selfie-photos")
@RequiredArgsConstructor
@Tag(name = "Selfie Photo", description = "셀카 사진 API")
public class SelfiePhotoController {

    private final SelfiePhotoCommandService selfiePhotoCommandService;
    private final SelfiePhotoQueryService selfiePhotoQueryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "셀카 사진 저장",
            description = "AR 카메라에서 촬영한 셀카 사진을 저장합니다. 선택한 컬렉션 아이템은 이미 획득된 상태여야 하며(오디오가이드 완청 후 획득 처리), 아직 획득하지 않은 아이템이면 실패합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<SelfiePhotoResponseDTO.SelfiePhotoSaveResponse> save(
            @CurrentUser User user,
            @RequestParam("spotId") Long spotId,
            @RequestParam("collectionItemId") Long collectionItemId,
            @RequestParam(value = "poseId", required = false) Long poseId,
            @RequestParam("storyId") Long storyId,
            @RequestPart("photo") MultipartFile photo
    ) {
        SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request = new SelfiePhotoRequestDTO.SelfiePhotoSaveRequest(
                spotId,
                collectionItemId,
                poseId,
                storyId,
                photo
        );
        return ApiResponse.of(SuccessCode.SELFIE_PHOTO_SAVED, selfiePhotoCommandService.save(user, request));
    }

    @DeleteMapping("/{selfiePhotoId}")
    @Operation(
            summary = "셀카 사진 삭제",
            description = "본인의 셀카 사진을 앨범과 부여세컷 선택 목록에서 삭제합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<Void> delete(@CurrentUser User user, @PathVariable Long selfiePhotoId) {
        selfiePhotoCommandService.delete(user, selfiePhotoId);
        return ApiResponse.of(SuccessCode.SELFIE_PHOTO_DELETED, null);
    }

    @GetMapping("/{selfiePhotoId}/file")
    @Operation(
            summary = "셀카 사진 파일 조회",
            description = "저장된 셀카 사진 파일을 소유 유저만 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<Resource> getFile(@CurrentUser User user, @PathVariable Long selfiePhotoId) {
        Resource resource = selfiePhotoQueryService.getFile(user, selfiePhotoId);
        return ResponseEntity.ok()
                .contentType(ImageMediaTypeResolver.resolve(resource.getFilename()))
                .body(resource);
    }
}

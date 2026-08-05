package com.example.timetrip.domain.album.controller;

import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.album.exception.AlbumErrorCode;
import com.example.timetrip.domain.album.exception.AlbumException;
import com.example.timetrip.domain.album.service.query.AlbumQueryService;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.user.annotation.CurrentUser;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
@Tag(name = "Album", description = "앨범 API")
public class AlbumController {

    private final AlbumQueryService albumQueryService;

    @GetMapping
    @Operation(
            summary = "앨범 목록 조회",
            description = "인물/유물별 저장된 셀카 사진 수, 대표 썸네일, 잠금 여부를 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<AlbumResponseDTO.AlbumListResponse> getAlbums(
            @CurrentUser User user,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(SuccessCode.ALBUMS_OK, albumQueryService.getAlbums(user, resolveLanguage(user, language)));
    }

    @GetMapping("/{collectionItemId}/photos")
    @Operation(
            summary = "특정 컬렉션 아이템 셀카 사진 목록 조회",
            description = "특정 인물/유물과 촬영한 내 셀카 사진 목록을 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<AlbumResponseDTO.AlbumPhotoListResponse> getPhotos(
            @CurrentUser User user,
            @PathVariable Long collectionItemId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.ALBUM_PHOTOS_OK,
                albumQueryService.getPhotos(user, collectionItemId, resolveLanguage(user, language))
        );
    }

    @GetMapping("/photos/{selfiePhotoId}")
    @Operation(
            summary = "셀카 사진 상세 조회",
            description = "앨범에서 특정 셀카 사진의 상세 정보를 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<AlbumResponseDTO.AlbumPhotoDetailResponse> getPhotoDetail(
            @CurrentUser User user,
            @PathVariable Long selfiePhotoId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.ALBUM_PHOTO_DETAIL_OK,
                albumQueryService.getPhotoDetail(user, selfiePhotoId, resolveLanguage(user, language))
        );
    }

    private String resolveLanguage(User user, String language) {
        if (language == null || language.isBlank()) {
            return CollectionResponseDTO.normalizeLanguage(user.getLanguage());
        }
        if (!CollectionResponseDTO.isSupportedLanguage(language)) {
            throw new AlbumException(AlbumErrorCode.INVALID_ALBUM_LANGUAGE);
        }
        return CollectionResponseDTO.normalizeLanguage(language);
    }
}

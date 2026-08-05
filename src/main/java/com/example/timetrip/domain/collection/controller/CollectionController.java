package com.example.timetrip.domain.collection.controller;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.service.query.CollectionQueryService;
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
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Collection", description = "컬렉션 API")
public class CollectionController {

    private final CollectionQueryService collectionQueryService;

    @GetMapping("/collections/{storyId}")
    @Operation(
            summary = "도감 카드 목록 조회",
            description = "스토리 기준 도감 카드 목록과 유저 획득 여부를 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollectionResponseDTO.CollectionItemListResponse> getCollectionItems(
            @CurrentUser User user,
            @PathVariable Long storyId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Long spotId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.COLLECTION_ITEMS_OK,
                collectionQueryService.getCollectionItems(
                        user,
                        storyId,
                        spotId,
                        parseType(type),
                        resolveLanguage(user, language)
                )
        );
    }

    @GetMapping("/collection-items/{collectionItemId}/poses")
    @Operation(
            summary = "컬렉션 아이템 포즈 목록 조회",
            description = "셀카 필터처럼 선택할 수 있는 인물/유물 포즈 목록을 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<CollectionResponseDTO.CollectionItemPoseListResponse> getCollectionItemPoses(
            @CurrentUser User user,
            @PathVariable Long collectionItemId,
            @RequestParam(required = false) String language
    ) {
        return ApiResponse.of(
                SuccessCode.COLLECTION_ITEM_POSES_OK,
                collectionQueryService.getCollectionItemPoses(collectionItemId, resolveLanguage(user, language))
        );
    }

    private CollectionItem.ItemType parseType(String type) {
        if (type == null || type.isBlank()) {
            return null;
        }

        try {
            return CollectionItem.ItemType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new CollectionException(CollectionErrorCode.INVALID_COLLECTION_ITEM_TYPE);
        }
    }

    private String resolveLanguage(User user, String language) {
        if (language == null || language.isBlank()) {
            return CollectionResponseDTO.normalizeLanguage(user.getLanguage());
        }
        if (!CollectionResponseDTO.isSupportedLanguage(language)) {
            throw new CollectionException(CollectionErrorCode.INVALID_COLLECTION_LANGUAGE);
        }
        return CollectionResponseDTO.normalizeLanguage(language);
    }
}

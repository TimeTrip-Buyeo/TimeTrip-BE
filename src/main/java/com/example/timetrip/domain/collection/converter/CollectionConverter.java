package com.example.timetrip.domain.collection.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class CollectionConverter {

    public static CollectionResponseDTO.CollectionItemListResponse toCollectionItemListResponse(
            List<CollectionItem> collectionItems,
            Map<Long, LocalDateTime> acquiredAtByItemId,
            String language
    ) {
        List<CollectionResponseDTO.CollectionItemResponse> itemResponses = collectionItems.stream()
                .map(item -> toCollectionItemResponse(item, acquiredAtByItemId.get(item.getId()), language))
                .toList();

        return new CollectionResponseDTO.CollectionItemListResponse(itemResponses);
    }

    public static CollectionResponseDTO.CollectionItemResponse toCollectionItemResponse(
            CollectionItem item,
            LocalDateTime acquiredAt,
            String language
    ) {
        boolean isAcquired = acquiredAt != null;

        return new CollectionResponseDTO.CollectionItemResponse(
                item.getId(),
                item.getStory().getId(),
                item.getSpot().getId(),
                CollectionResponseDTO.resolveName(item, language),
                item.getType().name().toLowerCase(),
                item.getIsCharacter(),
                isAcquired ? item.getCardImageUrl() : null,
                item.getBeforeImageUrl(),
                isAcquired,
                acquiredAt
        );
    }

    public static CollectionResponseDTO.AcquiredItemResponse toAcquiredItemResponse(
            CollectionItem item,
            String language
    ) {
        return new CollectionResponseDTO.AcquiredItemResponse(
                item.getId(),
                CollectionResponseDTO.resolveName(item, language),
                item.getCardImageUrl()
        );
    }

    public static CollectionResponseDTO.CollectionItemPoseListResponse toCollectionItemPoseListResponse(
            Long collectionItemId,
            List<CollectionItemPose> poses,
            String language
    ) {
        List<CollectionResponseDTO.CollectionItemPoseResponse> poseResponses = poses.stream()
                .map(pose -> toCollectionItemPoseResponse(pose, language))
                .toList();

        return new CollectionResponseDTO.CollectionItemPoseListResponse(collectionItemId, poseResponses);
    }

    public static CollectionResponseDTO.CollectionItemPoseResponse toCollectionItemPoseResponse(
            CollectionItemPose pose,
            String language
    ) {
        if (pose == null) {
            return null;
        }

        return new CollectionResponseDTO.CollectionItemPoseResponse(
                pose.getId(),
                CollectionResponseDTO.resolvePoseName(pose, language),
                pose.getPoseImageUrl(),
                pose.getThumbnailUrl(),
                pose.getSortOrder()
        );
    }
}

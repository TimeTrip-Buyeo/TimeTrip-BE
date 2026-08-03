package com.example.timetrip.domain.collection.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;

import java.util.List;
import java.util.Set;

public class CollectionConverter {

    public static CollectionResponseDTO.CollectionItemListResponse toCollectionItemListResponse(
            Long spotId,
            List<CollectionItem> collectionItems,
            Set<Long> acquiredItemIds,
            String language
    ) {
        List<CollectionResponseDTO.CollectionItemResponse> itemResponses = collectionItems.stream()
                .map(item -> toCollectionItemResponse(item, acquiredItemIds.contains(item.getId()), language))
                .toList();

        return new CollectionResponseDTO.CollectionItemListResponse(spotId, itemResponses);
    }

    public static CollectionResponseDTO.CollectionItemResponse toCollectionItemResponse(
            CollectionItem item,
            boolean isAcquired,
            String language
    ) {
        return new CollectionResponseDTO.CollectionItemResponse(
                item.getId(),
                CollectionResponseDTO.resolveName(item, language),
                item.getType().name().toLowerCase(),
                item.getIsCharacter(),
                item.getCardImageUrl(),
                item.getBeforeImageUrl(),
                isAcquired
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

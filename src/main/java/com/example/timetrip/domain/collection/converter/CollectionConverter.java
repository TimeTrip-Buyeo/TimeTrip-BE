package com.example.timetrip.domain.collection.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;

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
}

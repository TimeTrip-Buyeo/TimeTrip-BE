package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.user.entity.User;

public interface CollectionQueryService {

    CollectionResponseDTO.CollectionItemListResponse getCollectionItems(
            User user,
            Long storyId,
            Long spotId,
            CollectionItem.ItemType type,
            String language
    );

    CollectionResponseDTO.CollectionItemPoseListResponse getCollectionItemPoses(
            Long storyId,
            Long collectionItemId,
            String language
    );
}

package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.user.entity.User;

public interface CollectionQueryService {

    CollectionResponseDTO.CollectionItemListResponse getCollectionItems(
            User user,
            Long spotId,
            CollectionItem.ItemType type,
            String language
    );

    CollectionResponseDTO.CollectionItemPoseListResponse getCollectionItemPoses(
            Long spotId,
            Long collectionItemId,
            String language
    );
}

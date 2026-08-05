package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.story.entity.Story;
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
            Long collectionItemId,
            String language
    );

    CollectionResponseDTO.StoryTopicListResponse getStoryTopics(
            User user,
            Long spotId,
            Story.StoryType storyType,
            String language
    );

    CollectionResponseDTO.CollectionItemDetailResponse getCollectionItemDetail(
            User user,
            Long collectionItemId,
            String language
    );
}

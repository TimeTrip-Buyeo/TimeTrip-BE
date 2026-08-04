package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.converter.CollectionConverter;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.CollectionItemPoseRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CollectionQueryServiceImpl implements CollectionQueryService {

    private final StoryRepository storyRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final CollectionItemPoseRepository collectionItemPoseRepository;
    private final UserCollectionRepository userCollectionRepository;

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.CollectionItemListResponse getCollectionItems(
            User user,
            Long storyId,
            Long spotId,
            CollectionItem.ItemType type,
            String language
    ) {
        if (!storyRepository.existsById(storyId)) {
            throw new StoryException(StoryErrorCode.STORY_NOT_FOUND);
        }

        List<CollectionItem> collectionItems = findCollectionItems(storyId, spotId, type);

        Map<Long, LocalDateTime> acquiredAtByItemId = findAcquiredAtByItemId(user.getId(), collectionItems);
        return CollectionConverter.toCollectionItemListResponse(collectionItems, acquiredAtByItemId, language);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.CollectionItemPoseListResponse getCollectionItemPoses(
            Long storyId,
            Long collectionItemId,
            String language
    ) {
        if (!storyRepository.existsById(storyId)) {
            throw new StoryException(StoryErrorCode.STORY_NOT_FOUND);
        }
        if (!collectionItemRepository.existsByIdAndStoryId(collectionItemId, storyId)) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND);
        }

        List<CollectionItemPose> poses = collectionItemPoseRepository
                .findAllByCollectionItemIdOrderBySortOrderAscIdAsc(collectionItemId);

        return CollectionConverter.toCollectionItemPoseListResponse(collectionItemId, poses, language);
    }

    private List<CollectionItem> findCollectionItems(
            Long storyId,
            Long spotId,
            CollectionItem.ItemType type
    ) {
        if (spotId == null && type == null) {
            return collectionItemRepository.findAllByStoryIdOrderByIdAsc(storyId);
        }
        if (spotId == null) {
            return collectionItemRepository.findAllByStoryIdAndTypeOrderByIdAsc(storyId, type);
        }
        if (type == null) {
            return collectionItemRepository.findAllByStoryIdAndSpotIdOrderByIdAsc(storyId, spotId);
        }
        return collectionItemRepository.findAllByStoryIdAndSpotIdAndTypeOrderByIdAsc(storyId, spotId, type);
    }

    private Map<Long, LocalDateTime> findAcquiredAtByItemId(Long userId, List<CollectionItem> collectionItems) {
        List<Long> itemIds = collectionItems.stream()
                .map(CollectionItem::getId)
                .toList();

        if (itemIds.isEmpty()) {
            return Map.of();
        }

        return userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(userId, itemIds)
                .stream()
                .collect(Collectors.toMap(
                        userCollection -> userCollection.getCollectionItem().getId(),
                        UserCollection::getAcquiredAt
                ));
    }
}

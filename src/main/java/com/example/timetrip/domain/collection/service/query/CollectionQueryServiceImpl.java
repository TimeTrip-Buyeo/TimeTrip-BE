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
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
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
    private final SpotRepository spotRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final CollectionItemPoseRepository collectionItemPoseRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final AudioFileRepository audioFileRepository;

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
            Long collectionItemId,
            String language
    ) {
        if (!collectionItemRepository.existsById(collectionItemId)) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND);
        }

        List<CollectionItemPose> poses = collectionItemPoseRepository
                .findAllByCollectionItemIdOrderBySortOrderAscIdAsc(collectionItemId);

        return CollectionConverter.toCollectionItemPoseListResponse(collectionItemId, poses, language);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.StoryTopicListResponse getStoryTopics(
            User user,
            Long spotId,
            Story.StoryType storyType,
            String language
    ) {
        if (spotId != null && !spotRepository.existsById(spotId)) {
            throw new SpotException(SpotErrorCode.SPOT_NOT_FOUND);
        }

        List<Story> stories = findStories(spotId, storyType);

        List<CollectionResponseDTO.StoryTopicResponse> topics = stories.stream()
                .map(story -> toStoryTopicResponse(user.getId(), story, language))
                .toList();

        return new CollectionResponseDTO.StoryTopicListResponse(topics);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.CollectionItemDetailResponse getCollectionItemDetail(
            User user,
            Long collectionItemId,
            String language
    ) {
        CollectionItem item = collectionItemRepository.findById(collectionItemId)
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));

        LocalDateTime acquiredAt = userCollectionRepository
                .findFirstByUserIdAndCollectionItemId(user.getId(), collectionItemId)
                .map(UserCollection::getAcquiredAt)
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_ACQUIRED));

        List<AudioFile> audioFiles = audioFileRepository.findAllByStoryIdOrderByLanguageAsc(item.getStory().getId());

        return CollectionConverter.toCollectionItemDetailResponse(item, audioFiles, acquiredAt, language);
    }

    private CollectionResponseDTO.StoryTopicResponse toStoryTopicResponse(Long userId, Story story, String language) {
        List<CollectionItem> items = collectionItemRepository.findAllByStoryIdOrderByIdAsc(story.getId());
        List<Long> itemIds = items.stream().map(CollectionItem::getId).toList();

        List<Long> acquiredItemIds = itemIds.isEmpty()
                ? List.of()
                : userCollectionRepository.findAcquiredItemIds(userId, itemIds);

        String thumbnailUrl = items.stream()
                .filter(item -> acquiredItemIds.contains(item.getId()))
                .map(CollectionItem::getCardImageUrl)
                .findFirst()
                .orElse(null);

        return CollectionConverter.toStoryTopicResponse(
                story, items.size(), acquiredItemIds.size(), thumbnailUrl, language
        );
    }

    private List<Story> findStories(Long spotId, Story.StoryType storyType) {
        if (spotId == null && storyType == null) {
            return storyRepository.findAllByOrderByIdAsc();
        }
        if (spotId == null) {
            return storyRepository.findAllByStoryTypeOrderByIdAsc(storyType);
        }
        if (storyType == null) {
            return storyRepository.findAllBySpotIdOrderByIdAsc(spotId);
        }
        return storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(spotId, storyType);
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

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
import java.util.LinkedHashMap;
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
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));

        List<Long> topicStoryIds = findStories(spotId, story.getStoryType()).stream()
                .filter(candidate -> topicKey(candidate).equals(topicKey(story)))
                .map(Story::getId)
                .toList();

        List<CollectionItem> collectionItems = findCollectionItems(topicStoryIds, spotId, type);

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

        Map<Long, List<CollectionItem>> itemsByStoryId = findItemsByStoryId(stories);
        Map<Long, LocalDateTime> acquiredAtByItemId = findAcquiredAtByItemId(
                user.getId(), itemsByStoryId.values().stream().flatMap(List::stream).toList()
        );

        List<CollectionResponseDTO.StoryTopicResponse> topics = stories.stream()
                .collect(Collectors.groupingBy(
                        this::topicKey,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(topicStories -> toStoryTopicResponse(topicStories, itemsByStoryId, acquiredAtByItemId, language))
                .filter(topic -> topic.acquiredCollectionCount() > 0)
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

    private CollectionResponseDTO.StoryTopicResponse toStoryTopicResponse(
            List<Story> stories,
            Map<Long, List<CollectionItem>> itemsByStoryId,
            Map<Long, LocalDateTime> acquiredAtByItemId,
            String language
    ) {
        Story representativeStory = stories.get(0);
        List<CollectionItem> items = stories.stream()
                .flatMap(story -> itemsByStoryId.getOrDefault(story.getId(), List.of()).stream())
                .toList();

        List<CollectionItem> acquiredItems = items.stream()
                .filter(item -> acquiredAtByItemId.containsKey(item.getId()))
                .toList();

        String thumbnailUrl = acquiredItems.stream()
                .map(CollectionItem::getCardImageUrl)
                .findFirst()
                .orElse(null);

        return CollectionConverter.toStoryTopicResponse(
                representativeStory, items.size(), acquiredItems.size(), thumbnailUrl, language
        );
    }

    private Map<Long, List<CollectionItem>> findItemsByStoryId(List<Story> stories) {
        List<Long> storyIds = stories.stream().map(Story::getId).toList();

        if (storyIds.isEmpty()) {
            return Map.of();
        }

        return collectionItemRepository.findAllByStoryIdInOrderByIdAsc(storyIds).stream()
                .collect(Collectors.groupingBy(item -> item.getStory().getId()));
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
            List<Long> storyIds,
            Long spotId,
            CollectionItem.ItemType type
    ) {
        if (storyIds.isEmpty()) {
            return List.of();
        }
        return collectionItemRepository.findAllByStoryIdInOrderByIdAsc(storyIds).stream()
                .filter(item -> spotId == null || item.getSpot().getId().equals(spotId))
                .filter(item -> type == null || item.getType() == type)
                .toList();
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

    private TopicKey topicKey(Story story) {
        String titleKo = story.getTitleKo();
        if (titleKo == null || titleKo.isBlank()) {
            titleKo = "story:" + story.getId();
        }
        return new TopicKey(story.getStoryType(), titleKo.trim());
    }

    private record TopicKey(
            Story.StoryType storyType,
            String titleKo
    ) {
    }
}

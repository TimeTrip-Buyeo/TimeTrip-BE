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
import java.util.LinkedHashMap;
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
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));

        List<Long> storyIds = findTopicStoryIds(story);
        List<CollectionItem> collectionItems = findCollectionItems(storyIds, spotId, type);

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

        // 여러 스팟의 story가 같은 대주제(topic)를 공유하므로, 같은 타입/월 범위의 topic 단위로 묶어서 하나의 카드로 노출한다.
        Map<String, List<Story>> storiesByTopic = stories.stream()
                .collect(Collectors.groupingBy(this::topicKey, LinkedHashMap::new, Collectors.toList()));

        List<CollectionResponseDTO.StoryTopicResponse> topics = storiesByTopic.values().stream()
                .map(topicStories -> toStoryTopicResponse(topicStories, itemsByStoryId, acquiredAtByItemId, language))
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
            List<Story> topicStories,
            Map<Long, List<CollectionItem>> itemsByStoryId,
            Map<Long, LocalDateTime> acquiredAtByItemId,
            String language
    ) {
        List<CollectionItem> items = topicStories.stream()
                .flatMap(story -> itemsByStoryId.getOrDefault(story.getId(), List.of()).stream())
                .toList();

        List<CollectionItem> acquiredItems = items.stream()
                .filter(item -> acquiredAtByItemId.containsKey(item.getId()))
                .toList();

        String thumbnailUrl = acquiredItems.stream()
                .map(CollectionItem::getCardImageUrl)
                .findFirst()
                .orElse(null);

        List<Long> storyIds = topicStories.stream().map(Story::getId).toList();

        return CollectionConverter.toStoryTopicResponse(
                topicStories.get(0), storyIds, items.size(), acquiredItems.size(), thumbnailUrl, language
        );
    }

    // topicKo가 비어있는 story는 아직 대주제가 배정되지 않은 것이므로 story 단위로 각자 별도 카드로 노출한다.
    private String topicKey(Story story) {
        if (story.getTopicKo() == null || story.getTopicKo().isBlank()) {
            return "story-" + story.getId();
        }
        return story.getStoryType() + "|" + story.getStartMonth() + "|" + story.getEndMonth() + "|" + story.getTopicKo();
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

    private List<Long> findTopicStoryIds(Story story) {
        if (story.getTopicKo() == null || story.getTopicKo().isBlank()) {
            return List.of(story.getId());
        }

        return storyRepository.findAllByStoryTypeAndTopicKoAndStartMonthAndEndMonthOrderByIdAsc(
                        story.getStoryType(),
                        story.getTopicKo(),
                        story.getStartMonth(),
                        story.getEndMonth()
                )
                .stream()
                .map(Story::getId)
                .toList();
    }

    private List<CollectionItem> findCollectionItems(
            List<Long> storyIds,
            Long spotId,
            CollectionItem.ItemType type
    ) {
        if (spotId == null && type == null) {
            return collectionItemRepository.findAllByStoryIdInOrderByIdAsc(storyIds);
        }
        if (spotId == null) {
            return collectionItemRepository.findAllByStoryIdInAndTypeOrderByIdAsc(storyIds, type);
        }
        if (type == null) {
            return collectionItemRepository.findAllByStoryIdInAndSpotIdOrderByIdAsc(storyIds, spotId);
        }
        return collectionItemRepository.findAllByStoryIdInAndSpotIdAndTypeOrderByIdAsc(storyIds, spotId, type);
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

package com.example.timetrip.domain.collection.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static com.example.timetrip.global.util.MediaUrlUtils.encodeHttpUrl;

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
                CollectionResponseDTO.resolveShortDescription(item, language),
                item.getType().name().toLowerCase(),
                item.getIsCharacter(),
                isAcquired ? encodeHttpUrl(item.getCardImageUrl()) : null,
                encodeHttpUrl(item.getBeforeImageUrl()),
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
                encodeHttpUrl(item.getCardImageUrl())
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
                encodeHttpUrl(pose.getPoseImageUrl()),
                encodeHttpUrl(pose.getThumbnailUrl()),
                pose.getSortOrder()
        );
    }

    public static CollectionResponseDTO.StoryTopicResponse toStoryTopicResponse(
            Story representativeStory,
            List<Long> storyIds,
            int totalCollectionCount,
            int acquiredCollectionCount,
            String thumbnailUrl,
            String language
    ) {
        int progressRate = totalCollectionCount == 0
                ? 0
                : (int) Math.round(acquiredCollectionCount * 100.0 / totalCollectionCount);

        return new CollectionResponseDTO.StoryTopicResponse(
                storyIds,
                CollectionResponseDTO.resolveTopicTitle(representativeStory, language),
                encodeHttpUrl(thumbnailUrl),
                totalCollectionCount,
                acquiredCollectionCount,
                progressRate
        );
    }

    public static CollectionResponseDTO.CollectionItemDetailResponse toCollectionItemDetailResponse(
            CollectionItem item,
            List<AudioFile> audioFiles,
            LocalDateTime acquiredAt,
            String language
    ) {
        // 이 시점엔 서비스 계층에서 이미 획득 여부를 검증했으므로 acquiredAt은 항상 non-null이다.
        return new CollectionResponseDTO.CollectionItemDetailResponse(
                item.getId(),
                item.getStory().getId(),
                item.getSpot().getId(),
                CollectionResponseDTO.resolveSpotName(item.getSpot(), language),
                CollectionResponseDTO.resolveName(item, language),
                CollectionResponseDTO.resolveShortDescription(item, language),
                item.getType().name().toLowerCase(),
                item.getIsCharacter(),
                encodeHttpUrl(item.getCardImageUrl()),
                encodeHttpUrl(item.getDetailImageUrl()),
                CollectionResponseDTO.resolveLocation(item, language),
                CollectionResponseDTO.resolvePeriod(item, language),
                CollectionResponseDTO.resolveMainFeature(item, language),
                CollectionResponseDTO.resolveDescription(item, language),
                item.getSourceCredit(),
                audioFiles.stream().map(CollectionConverter::toAudioFileResponse).toList(),
                true,
                acquiredAt
        );
    }

    private static CollectionResponseDTO.AudioFileResponse toAudioFileResponse(AudioFile audioFile) {
        return new CollectionResponseDTO.AudioFileResponse(
                audioFile.getLanguage(),
                encodeHttpUrl(audioFile.getFilePath()),
                audioFile.getDurationSec(),
                audioFile.getScript()
        );
    }

    public static CollectionResponseDTO.CollectionItemAcquireResponse toCollectionItemAcquireResponse(
            UserCollection userCollection,
            String language
    ) {
        CollectionItem item = userCollection.getCollectionItem();
        String name = CollectionResponseDTO.resolveName(item, language);

        return new CollectionResponseDTO.CollectionItemAcquireResponse(
                userCollection.getId(),
                item.getId(),
                name,
                item.getType().name().toLowerCase(),
                item.getIsCharacter(),
                encodeHttpUrl(item.getCardImageUrl()),
                userCollection.getAcquiredAt(),
                "도감 획득!",
                name + " 획득 완료! 도감에서 확인해보세요."
        );
    }

}

package com.example.timetrip.domain.collection.dto;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public class CollectionResponseDTO {

    private static final Set<String> SUPPORTED_LANGUAGES = Set.of("ko", "en", "ja", "jp", "zh");

    public record CollectionItemListResponse(
            List<CollectionItemResponse> items
    ) {
    }

    public record CollectionItemResponse(
            Long collectionItemId,
            Long storyId,
            Long spotId,
            String name,
            String shortDescription,
            String type,
            Boolean isCharacter,
            String cardImageUrl,
            String beforeImageUrl,
            Boolean isAcquired,
            LocalDateTime acquiredAt
    ) {
    }

    public record AcquiredItemResponse(
            Long id,
            String name,
            String cardImageUrl
    ) {
    }

    public record CollectionItemPoseListResponse(
            Long collectionItemId,
            List<CollectionItemPoseResponse> poses
    ) {
    }

    public record CollectionItemPoseResponse(
            Long id,
            String name,
            String poseImageUrl,
            String thumbnailUrl,
            Integer sortOrder
    ) {
    }

    public record StoryTopicListResponse(
            List<StoryTopicResponse> stories
    ) {
    }

    public record StoryTopicResponse(
            List<Long> storyIds,
            String title,
            String thumbnailUrl,
            Integer totalCollectionCount,
            Integer acquiredCollectionCount,
            Integer progressRate
    ) {
    }

    public record CollectionItemDetailResponse(
            Long collectionItemId,
            Long storyId,
            Long spotId,
            String spotName,
            String name,
            String shortDescription,
            String type,
            Boolean isCharacter,
            String cardImageUrl,
            String detailImageUrl,
            String location,
            String period,
            String mainFeature,
            String description,
            String sourceCredit,
            List<AudioFileResponse> audioFiles,
            Boolean isAcquired,
            LocalDateTime acquiredAt
    ) {
    }

    public record AudioFileResponse(
            String language,
            String filePath,
            Integer durationSec,
            String script
    ) {
    }

    public record CollectionItemAcquireResponse(
            Long userCollectionId,
            Long collectionItemId,
            String name,
            String type,
            Boolean isCharacter,
            String cardImageUrl,
            LocalDateTime acquiredAt,
            String popupTitle,
            String popupMessage
    ) {
    }

    public static String resolveName(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getNameEn(), item.getNameKo());
            case "ja" -> fallback(item.getNameJp(), item.getNameKo());
            case "zh" -> fallback(item.getNameZh(), item.getNameKo());
            default -> item.getNameKo();
        };
    }

    public static String resolveDescription(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getDescriptionEn(), item.getDescriptionKo());
            case "ja" -> fallback(item.getDescriptionJp(), item.getDescriptionKo());
            case "zh" -> fallback(item.getDescriptionZh(), item.getDescriptionKo());
            default -> item.getDescriptionKo();
        };
    }

    public static String resolveShortDescription(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getShortDescriptionEn(), fallback(item.getShortDescriptionKo(), item.getDescriptionKo()));
            case "ja" -> fallback(item.getShortDescriptionJp(), fallback(item.getShortDescriptionKo(), item.getDescriptionKo()));
            case "zh" -> fallback(item.getShortDescriptionZh(), fallback(item.getShortDescriptionKo(), item.getDescriptionKo()));
            default -> fallback(item.getShortDescriptionKo(), item.getDescriptionKo());
        };
    }

    public static String resolveLocation(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getLocationEn(), item.getLocationKo());
            case "ja" -> fallback(item.getLocationJp(), item.getLocationKo());
            case "zh" -> fallback(item.getLocationZh(), item.getLocationKo());
            default -> item.getLocationKo();
        };
    }

    public static String resolvePeriod(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getPeriodEn(), item.getPeriodKo());
            case "ja" -> fallback(item.getPeriodJp(), item.getPeriodKo());
            case "zh" -> fallback(item.getPeriodZh(), item.getPeriodKo());
            default -> item.getPeriodKo();
        };
    }

    public static String resolveMainFeature(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getMainFeatureEn(), fallback(item.getMainFeatureKo(), item.getDescriptionKo()));
            case "ja" -> fallback(item.getMainFeatureJp(), fallback(item.getMainFeatureKo(), item.getDescriptionKo()));
            case "zh" -> fallback(item.getMainFeatureZh(), fallback(item.getMainFeatureKo(), item.getDescriptionKo()));
            default -> fallback(item.getMainFeatureKo(), item.getDescriptionKo());
        };
    }

    public static String resolveSpotName(Spot spot, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(spot.getNameEn(), spot.getNameKo());
            case "ja" -> fallback(spot.getNameJp(), spot.getNameKo());
            case "zh" -> fallback(spot.getNameZh(), spot.getNameKo());
            default -> spot.getNameKo();
        };
    }

    public static String resolveStoryTitle(Story story, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(story.getTitleEn(), story.getTitleKo());
            case "ja" -> fallback(story.getTitleJa(), story.getTitleKo());
            case "zh" -> fallback(story.getTitleZh(), story.getTitleKo());
            default -> story.getTitleKo();
        };
    }

    public static String resolveTopicTitle(Story story, String language) {
        if (story.getTopicKo() == null || story.getTopicKo().isBlank()) {
            // 아직 대주제가 배정되지 않은 story는 자기 자신의 title을 그대로 보여준다.
            return resolveStoryTitle(story, language);
        }
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(story.getTopicEn(), story.getTopicKo());
            case "ja" -> fallback(story.getTopicJa(), story.getTopicKo());
            case "zh" -> fallback(story.getTopicZh(), story.getTopicKo());
            default -> story.getTopicKo();
        };
    }

    public static String resolvePoseName(CollectionItemPose pose, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(pose.getNameEn(), pose.getNameKo());
            case "ja" -> fallback(pose.getNameJp(), pose.getNameKo());
            case "zh" -> fallback(pose.getNameZh(), pose.getNameKo());
            default -> pose.getNameKo();
        };
    }

    public static boolean isSupportedLanguage(String language) {
        return language == null || language.isBlank() || SUPPORTED_LANGUAGES.contains(language.toLowerCase());
    }

    public static String normalizeLanguage(String language) {
        if (language == null || language.isBlank()) {
            return "ko";
        }
        String normalized = language.toLowerCase();
        if (normalized.equals("jp")) {
            return "ja";
        }
        return switch (normalized) {
            case "ko", "en", "ja", "zh" -> normalized;
            default -> "ko";
        };
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}

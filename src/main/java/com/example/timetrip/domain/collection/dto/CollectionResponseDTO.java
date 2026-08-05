package com.example.timetrip.domain.collection.dto;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;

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

    public static String resolveName(CollectionItem item, String language) {
        return switch (normalizeLanguage(language)) {
            case "en" -> fallback(item.getNameEn(), item.getNameKo());
            case "ja" -> fallback(item.getNameJp(), item.getNameKo());
            case "zh" -> fallback(item.getNameZh(), item.getNameKo());
            default -> item.getNameKo();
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

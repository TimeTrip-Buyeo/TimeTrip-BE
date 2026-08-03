package com.example.timetrip.domain.collection.dto;

import com.example.timetrip.domain.collection.entity.CollectionItem;

import java.util.List;

public class CollectionResponseDTO {

    public record CollectionItemListResponse(
            Long spotId,
            List<CollectionItemResponse> collectionItems
    ) {
    }

    public record CollectionItemResponse(
            Long id,
            String name,
            String type,
            Boolean isCharacter,
            String cardImageUrl,
            String beforeImageUrl,
            Boolean isAcquired
    ) {
    }

    public record AcquiredItemResponse(
            Long id,
            String name,
            String cardImageUrl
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

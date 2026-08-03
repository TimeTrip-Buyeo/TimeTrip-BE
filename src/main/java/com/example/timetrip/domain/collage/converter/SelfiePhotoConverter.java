package com.example.timetrip.domain.collage.converter;

import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.converter.CollectionConverter;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;

public class SelfiePhotoConverter {

    public static SelfiePhotoResponseDTO.SelfiePhotoSaveResponse toSelfiePhotoSaveResponse(
            SelfiePhoto selfiePhoto,
            Spot spot,
            Story story,
            CollectionItem collectionItem,
            String language
    ) {
        return new SelfiePhotoResponseDTO.SelfiePhotoSaveResponse(
                selfiePhoto.getId(),
                "/api/selfie-photos/" + selfiePhoto.getId() + "/file",
                spot.getNameKo(),
                resolveStoryTitle(story, language),
                "장소: " + spot.getNameKo(),
                selfiePhoto.getTakenAt(),
                true,
                CollectionConverter.toAcquiredItemResponse(collectionItem, language)
        );
    }

    private static String resolveStoryTitle(Story story, String language) {
        return switch (language) {
            case "en" -> fallback(story.getTitleEn(), story.getTitleKo());
            case "ja" -> fallback(story.getTitleJa(), story.getTitleKo());
            case "zh" -> fallback(story.getTitleZh(), story.getTitleKo());
            default -> story.getTitleKo();
        };
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}

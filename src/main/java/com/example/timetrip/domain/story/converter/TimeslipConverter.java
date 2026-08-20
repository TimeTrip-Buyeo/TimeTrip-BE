package com.example.timetrip.domain.story.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import com.example.timetrip.global.util.MediaUrlUtils;

import java.util.List;

public class TimeslipConverter {

    public static TimeslipResponseDTO.TimeslipOverlayResponse toTimeslipOverlayResponse(
            Spot spot,
            Story story,
            CollectionItem collectionItem,
            boolean isAcquired,
            AudioFile audioFile,
            String language
    ) {
        return new TimeslipResponseDTO.TimeslipOverlayResponse(
                spot.getId(),
                CollectionResponseDTO.resolveSpotName(spot, language),
                imageUrl(story.getOverlayImageUrl()),
                story.getGuideText(),
                story.getId(),
                CollectionResponseDTO.resolveStoryTitle(story, language),
                toCollectionItemSummary(collectionItem, isAcquired, language),
                toAudioGuideSummary(audioFile, story, language)
        );
    }

    public static TimeslipResponseDTO.CollectionItemSummary toCollectionItemSummary(
            CollectionItem item,
            boolean isAcquired,
            String language
    ) {
        return new TimeslipResponseDTO.CollectionItemSummary(
                item.getId(),
                CollectionResponseDTO.resolveName(item, language),
                imageUrl(item.getCardImageUrl()),
                imageUrl(item.getBeforeImageUrl()),
                isAcquired
        );
    }

    public static TimeslipResponseDTO.AudioGuideSummary toAudioGuideSummary(AudioFile audioFile, Story story, String language) {
        if (audioFile == null) {
            return null;
        }
        return new TimeslipResponseDTO.AudioGuideSummary(
                audioFile.getId(),
                CollectionResponseDTO.resolveStoryTitle(story, language),
                audioFile.getLanguage(),
                audioFile.getFilePath(),
                audioFile.getDurationSec()
        );
    }

    public static TimeslipResponseDTO.TimeslipPhotoSaveResponse toTimeslipPhotoSaveResponse(
            TimeslipPhoto timeslipPhoto,
            Story story,
            String language
    ) {
        return new TimeslipResponseDTO.TimeslipPhotoSaveResponse(
                timeslipPhoto.getId(),
                "/api/timeslip-photos/" + timeslipPhoto.getId() + "/file",
                imageUrl(timeslipPhoto.getOverlayImageUrl()),
                CollectionResponseDTO.resolveStoryTitle(story, language),
                timeslipPhoto.getTakenAt()
        );
    }

    public static TimeslipResponseDTO.SpotStoryResponse toSpotStoryResponse(
            Story story,
            int month,
            AudioFile audioFile,
            String language
    ) {
        return new TimeslipResponseDTO.SpotStoryResponse(
                story.getId(),
                story.getSpot().getId(),
                month,
                CollectionResponseDTO.resolveStoryTitle(story, language),
                story.getStoryType().name().toLowerCase(),
                resolveLocationLabel(story.getSpot(), language),
                toAudioGuideSummary(audioFile, story, language)
        );
    }

    public static TimeslipResponseDTO.AudioGuideResponse toAudioGuideResponse(
            AudioFile audioFile,
            Story story,
            List<String> availableLanguages,
            String language
    ) {
        return new TimeslipResponseDTO.AudioGuideResponse(
                audioFile.getId(),
                story.getId(),
                CollectionResponseDTO.resolveStoryTitle(story, language),
                audioFile.getLanguage(),
                audioFile.getFilePath(),
                audioFile.getDurationSec(),
                availableLanguages
        );
    }

    private static String resolveLocationLabel(Spot spot, String language) {
        String prefix = switch (CollectionResponseDTO.normalizeLanguage(language)) {
            case "en" -> "Location: ";
            case "ja" -> "場所: ";
            case "zh" -> "地点: ";
            default -> "장소: ";
        };
        return prefix + CollectionResponseDTO.resolveSpotName(spot, language);
    }

    private static String imageUrl(String url) {
        return MediaUrlUtils.encodeHttpUrl(url);
    }
}

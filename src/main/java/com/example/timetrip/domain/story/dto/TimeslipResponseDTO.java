package com.example.timetrip.domain.story.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TimeslipResponseDTO {

    public record TimeslipOverlayResponse(
            Long spotId,
            String spotName,
            String overlayImageUrl,
            String guideText,
            Long storyId,
            String storyTitle,
            CollectionItemSummary collectionItem,
            AudioGuideSummary audioGuide
    ) {
    }

    public record CollectionItemSummary(
            Long collectionItemId,
            String name,
            String cardImageUrl,
            String beforeImageUrl,
            Boolean isAcquired
    ) {
    }

    public record AudioGuideSummary(
            Long audioGuideId,
            String title,
            String language,
            String filePath,
            Integer durationSec,
            String script
    ) {
    }

    public record TimeslipPhotoSaveResponse(
            Long timeslipPhotoId,
            String resultPhotoUrl,
            String overlayImageUrl,
            String storyTitle,
            LocalDateTime takenAt
    ) {
    }

    public record SpotStoryResponse(
            Long storyId,
            Long spotId,
            Integer month,
            String title,
            String storyType,
            String locationLabel,
            AudioGuideSummary audioGuide
    ) {
    }

    public record AudioGuideResponse(
            Long audioGuideId,
            Long storyId,
            String externalAudioGuideId,
            String source,
            String title,
            String language,
            String filePath,
            Integer durationSec,
            String script,
            List<String> availableLanguages
    ) {
    }
}

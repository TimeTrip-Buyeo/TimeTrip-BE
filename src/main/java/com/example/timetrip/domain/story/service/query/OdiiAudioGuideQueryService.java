package com.example.timetrip.domain.story.service.query;

import java.util.List;

public interface OdiiAudioGuideQueryService {

    List<OdiiAudioGuideCandidate> findNearbyStories(
            double latitude,
            double longitude,
            int radiusMeters,
            int numOfRows,
            String language
    );

    default List<OdiiAudioGuideCandidate> findNearbyKoreanStories(
            double latitude,
            double longitude,
            int radiusMeters,
            int numOfRows
    ) {
        return findNearbyStories(latitude, longitude, radiusMeters, numOfRows, "ko");
    }

    record OdiiAudioGuideCandidate(
            String externalStoryId,
            String title,
            String script,
            String audioUrl,
            Integer durationSec,
            Double distanceMeters
    ) {
    }
}

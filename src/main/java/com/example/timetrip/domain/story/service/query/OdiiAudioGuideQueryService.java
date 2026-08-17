package com.example.timetrip.domain.story.service.query;

import java.util.List;

public interface OdiiAudioGuideQueryService {

    List<OdiiAudioGuideCandidate> findNearbyKoreanStories(
            double latitude,
            double longitude,
            int radiusMeters,
            int numOfRows
    );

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

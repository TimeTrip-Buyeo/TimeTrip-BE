package com.example.timetrip.domain.spot.dto.response;

public record NearbyNameCandidate(
        String contentId,
        String title,
        Double distanceMeters
) {
}

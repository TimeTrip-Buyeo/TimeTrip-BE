package com.example.timetrip.domain.spot.dto.response;

public record TourDetailResponse(
        String contentId,
        String address,
        Double latitude,
        Double longitude,
        String thumbnailUrl
) {
}

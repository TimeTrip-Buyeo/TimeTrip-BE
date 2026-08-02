package com.example.timetrip.domain.spot.dto;

import com.example.timetrip.domain.spot.entity.Spot;

public class SpotResponseDTO {

    public record SpotResponse(
            Long id,
            String nameKo,
            String nameEn,
            String nameJp,
            String nameZh,
            Double latitude,
            Double longitude,
            String address,
            String thumbnailUrl,
            Spot.SpotType spotType
    ) {
    }

    public record AddressSearchResponse(
            String contentId,
            String placeName,
            String address,
            Double latitude,
            Double longitude
    ) {
    }

    public record NearbyNameCandidate(
            String contentId,
            String title,
            Double distanceMeters
    ) {
    }

    public record TourDetailResponse(
            String contentId,
            String address,
            Double latitude,
            Double longitude,
            String thumbnailUrl
    ) {
    }
}

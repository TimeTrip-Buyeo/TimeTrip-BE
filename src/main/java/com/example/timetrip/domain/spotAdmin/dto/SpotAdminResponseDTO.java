package com.example.timetrip.domain.spotAdmin.dto;

public class SpotAdminResponseDTO {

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

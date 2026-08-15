package com.example.timetrip.domain.spotAdmin.dto;

import java.util.List;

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

    public record NormalStorySyncResponse(
            int totalSpotCount,
            int createdCount,
            int updatedCount,
            int skippedCount,
            int notFoundCount,
            List<NormalStorySyncItem> results
    ) {
    }

    public record NormalStorySyncItem(
            Long spotId,
            String spotName,
            Long storyId,
            String externalStoryId,
            String title,
            String audioUrl,
            SyncStatus status,
            String message
    ) {
    }

    public enum SyncStatus {
        CREATED, UPDATED, SKIPPED_EXISTS, NOT_FOUND
    }
}

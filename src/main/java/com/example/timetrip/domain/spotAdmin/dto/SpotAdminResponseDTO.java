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
            int failedCount,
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

    // FAILED: 이 스팟 처리 중 예외(Odii 응답 오류, 타임아웃, 저장 실패 등)가 발생해 건너뛴 경우.
    // 스팟별로 별도 트랜잭션에서 처리되므로, 다른 스팟의 성공 결과에는 영향을 주지 않는다.
    public enum SyncStatus {
        CREATED, UPDATED, SKIPPED_EXISTS, NOT_FOUND, FAILED
    }
}

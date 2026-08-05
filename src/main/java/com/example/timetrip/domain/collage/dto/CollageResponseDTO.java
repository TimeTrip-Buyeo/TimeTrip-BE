package com.example.timetrip.domain.collage.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CollageResponseDTO {

    public record SelfiePhotoOptionListResponse(
            List<SelfiePhotoOptionResponse> selfiePhotos
    ) {
    }

    public record SelfiePhotoOptionResponse(
            Long selfiePhotoId,
            String photoUrl,
            Long collectionItemId,
            String collectionItemName,
            Long spotId,
            String spotName,
            LocalDateTime takenAt
    ) {
    }

    public record CollageCreateResponse(
            Long collageId,
            String imageUrl,
            Long frameId,
            String frameImageUrl,
            LocalDateTime createdAt,
            Boolean shareable
    ) {
    }

    public record CollageListResponse(
            List<CollageSummaryResponse> collages
    ) {
    }

    public record CollageSummaryResponse(
            Long collageId,
            String thumbnailUrl,
            LocalDateTime createdAt
    ) {
    }

    public record CollageDetailResponse(
            Long collageId,
            String imageUrl,
            Long frameId,
            String frameImageUrl,
            List<CollagePhotoResponse> photos,
            LocalDateTime createdAt,
            Boolean shareable
    ) {
    }

    public record CollagePhotoResponse(
            Long selfiePhotoId,
            String photoUrl,
            Integer slotNumber
    ) {
    }

    public record FrameListResponse(
            List<FrameResponse> frames
    ) {
    }

    public record FrameResponse(
            Long frameId,
            String name,
            String frameImageUrl
    ) {
    }
}

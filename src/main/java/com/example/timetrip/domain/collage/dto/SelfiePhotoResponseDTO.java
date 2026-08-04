package com.example.timetrip.domain.collage.dto;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;

import java.time.LocalDateTime;

public class SelfiePhotoResponseDTO {

    public record SelfiePhotoSaveResponse(
            Long selfiePhotoId,
            String photoUrl,
            String spotName,
            String storyTitle,
            String locationLabel,
            LocalDateTime takenAt,
            Boolean collectionAcquired,
            CollectionResponseDTO.AcquiredItemResponse acquiredItem,
            CollectionResponseDTO.CollectionItemPoseResponse selectedPose
    ) {
    }
}

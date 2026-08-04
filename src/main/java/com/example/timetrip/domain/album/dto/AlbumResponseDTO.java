package com.example.timetrip.domain.album.dto;

import java.time.LocalDateTime;
import java.util.List;

public class AlbumResponseDTO {

    public record AlbumListResponse(
            List<AlbumResponse> albums
    ) {
    }

    public record AlbumResponse(
            Long collectionItemId,
            String name,
            String spotName,
            String thumbnailUrl,
            Long photoCount,
            Boolean isLocked
    ) {
    }

    public record AlbumPhotoListResponse(
            Long collectionItemId,
            String name,
            List<AlbumPhotoResponse> photos
    ) {
    }

    public record AlbumPhotoResponse(
            Long selfiePhotoId,
            String photoUrl,
            LocalDateTime takenAt
    ) {
    }

    public record AlbumPhotoDetailResponse(
            Long selfiePhotoId,
            Long userId,
            Long collectionItemId,
            String personName,
            String spotName,
            String photoUrl,
            LocalDateTime takenAt,
            Boolean shareable
    ) {
    }
}

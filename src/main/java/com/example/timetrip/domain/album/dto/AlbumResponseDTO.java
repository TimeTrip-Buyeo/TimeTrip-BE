package com.example.timetrip.domain.album.dto;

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
}

package com.example.timetrip.domain.spot.dto;

import com.example.timetrip.domain.spot.entity.Spot;

public class SpotRequestDTO {

    public record SpotCreateRequest(
            String query,
            String nameEn,
            String nameJp,
            String nameZh,
            String thumbnailUrl,
            Spot.SpotType spotType
    ) {
    }

    public record SpotRegisterRequest(
            String contentId,
            String nameKo,
            String nameEn,
            String nameJp,
            String nameZh,
            Spot.SpotType spotType
    ) {
    }

    public record SpotUpdateRequest(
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

    public enum TourLanguage {
        EN, JP, ZH
    }
}

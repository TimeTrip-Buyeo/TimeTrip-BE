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
}

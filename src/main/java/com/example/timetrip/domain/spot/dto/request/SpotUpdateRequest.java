package com.example.timetrip.domain.spot.dto.request;

import com.example.timetrip.domain.spot.entity.Spot;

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

package com.example.timetrip.domain.spot.dto.request;

import com.example.timetrip.domain.spot.entity.Spot;

public record SpotCreateRequest(
        String query,
        String nameEn,
        String nameJp,
        String nameZh,
        String thumbnailUrl,
        Spot.SpotType spotType
) {
}

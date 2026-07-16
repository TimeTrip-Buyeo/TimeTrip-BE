package com.example.timetrip.domain.spot.dto.request;

import com.example.timetrip.domain.spot.entity.Spot;

public record SpotRegisterRequest(
        String contentId,
        String nameKo,
        String nameEn,
        String nameJp,
        String nameZh,
        Spot.SpotType spotType
) {
}

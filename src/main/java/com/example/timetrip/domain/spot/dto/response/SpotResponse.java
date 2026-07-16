package com.example.timetrip.domain.spot.dto.response;

import com.example.timetrip.domain.spot.entity.Spot;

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

    public static SpotResponse from(Spot spot) {
        return new SpotResponse(
                spot.getId(),
                spot.getNameKo(),
                spot.getNameEn(),
                spot.getNameJp(),
                spot.getNameZh(),
                spot.getLatitude(),
                spot.getLongitude(),
                spot.getAddress(),
                spot.getThumbnailUrl(),
                spot.getSpotType()
        );
    }
}

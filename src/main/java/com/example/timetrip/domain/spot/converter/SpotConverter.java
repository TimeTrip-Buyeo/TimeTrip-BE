package com.example.timetrip.domain.spot.converter;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;

public class SpotConverter {

    public static SpotResponseDTO.SpotResponse toSpotResponse(Spot spot) {
        return new SpotResponseDTO.SpotResponse(
                spot.getId(),
                spot.getNameKo(),
                spot.getNameEn(),
                spot.getNameJp(),
                spot.getNameZh(),
                spot.getLatitude(),
                spot.getLongitude(),
                spot.getThumbnailUrl(),
                spot.getSpotType()
        );
    }

    public static SpotResponseDTO.SpotDetailResponse toSpotDetailResponse(Spot spot) {
        return toSpotDetailResponse(spot, null);
    }

    public static SpotResponseDTO.SpotDetailResponse toSpotDetailResponse(
            Spot spot,
            Story.StoryType currentStoryType
    ) {
        return new SpotResponseDTO.SpotDetailResponse(
                spot.getId(),
                spot.getNameKo(),
                spot.getNameEn(),
                spot.getNameJp(),
                spot.getNameZh(),
                spot.getLatitude(),
                spot.getLongitude(),
                spot.getAddress(),
                spot.getThumbnailUrl(),
                spot.getSpotType(),
                currentStoryType
        );
    }
}

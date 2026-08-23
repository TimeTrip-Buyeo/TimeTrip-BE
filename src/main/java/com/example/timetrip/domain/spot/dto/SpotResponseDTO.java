package com.example.timetrip.domain.spot.dto;

import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;

public class SpotResponseDTO {

    // 지도 화면용 목록 조회 응답. 핀 표시에 필요한 값만 담아 가볍게 유지한다.
    public record SpotResponse(
            Long id,
            String nameKo,
            String nameEn,
            String nameJp,
            String nameZh,
            Double latitude,
            Double longitude,
            String thumbnailUrl,
            Spot.SpotType spotType
    ) {
    }

    // 바텀시트 상세 조회 응답. 목록 응답 필드 + address.
    public record SpotDetailResponse(
            Long id,
            String nameKo,
            String nameEn,
            String nameJp,
            String nameZh,
            Double latitude,
            Double longitude,
            String address,
            String thumbnailUrl,
            Spot.SpotType spotType,
            Story.StoryType currentStoryType
    ) {
    }
}

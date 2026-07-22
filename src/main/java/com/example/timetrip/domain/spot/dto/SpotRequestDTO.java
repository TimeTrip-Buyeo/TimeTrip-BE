package com.example.timetrip.domain.spot.dto;

import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.global.common.PatchableString;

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

    // nameEn/nameJp/nameZh/thumbnailUrl은 PatchableString으로 받아 "필드 생략(변경 안 함)"과
    // "null 명시(값 지움)"를 구분한다. 나머지 필드는 DB에서 NOT NULL이라 지울 수 있는 값이 아니므로 그대로 둔다.
    public record SpotUpdateRequest(
            String nameKo,
            PatchableString nameEn,
            PatchableString nameJp,
            PatchableString nameZh,
            Double latitude,
            Double longitude,
            String address,
            PatchableString thumbnailUrl,
            Spot.SpotType spotType
    ) {
    }

    public enum TourLanguage {
        EN, JP, ZH
    }
}

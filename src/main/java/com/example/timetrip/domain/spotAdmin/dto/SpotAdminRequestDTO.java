package com.example.timetrip.domain.spotAdmin.dto;

import com.example.timetrip.domain.spot.entity.Spot;

public class SpotAdminRequestDTO {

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

    public record NormalStorySyncRequest(
            Integer radiusMeters,
            Integer numOfRows,
            Boolean overwrite
    ) {
        public int resolvedRadiusMeters() {
            return radiusMeters == null ? 500 : radiusMeters;
        }

        public int resolvedNumOfRows() {
            return numOfRows == null ? 10 : numOfRows;
        }

        public boolean shouldOverwrite() {
            return Boolean.TRUE.equals(overwrite);
        }
    }

    public enum TourLanguage {
        EN, JP, ZH
    }
}

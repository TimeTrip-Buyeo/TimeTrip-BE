package com.example.timetrip.domain.spot.dto.response;

public record AddressSearchResponse(
        String contentId,
        String placeName,
        String address,
        Double latitude,
        Double longitude
) {
}

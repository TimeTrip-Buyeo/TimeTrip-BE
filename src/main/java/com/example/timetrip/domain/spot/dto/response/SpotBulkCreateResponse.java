package com.example.timetrip.domain.spot.dto.response;

import java.util.List;

public record SpotBulkCreateResponse(
        List<SpotResponse> created,
        List<Failure> failed
) {

    public record Failure(
            String query,
            String reason
    ) {
    }
}

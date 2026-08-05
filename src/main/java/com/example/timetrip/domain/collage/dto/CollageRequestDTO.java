package com.example.timetrip.domain.collage.dto;

import java.util.List;

public class CollageRequestDTO {

    public record CollageCreateRequest(
            List<Long> selfiePhotoIds,
            Long frameId
    ) {
    }
}

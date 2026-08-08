package com.example.timetrip.domain.story.dto;

import org.springframework.web.multipart.MultipartFile;

public class TimeslipRequestDTO {

    public record TimeslipPhotoSaveRequest(
            Long storyId,
            Long spotId,
            MultipartFile photo
    ) {
    }
}

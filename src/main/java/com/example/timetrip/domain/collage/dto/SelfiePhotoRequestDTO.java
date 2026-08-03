package com.example.timetrip.domain.collage.dto;

import org.springframework.web.multipart.MultipartFile;

public class SelfiePhotoRequestDTO {

    public record SelfiePhotoSaveRequest(
            Long spotId,
            Long collectionItemId,
            Long poseId,
            Long storyId,
            MultipartFile photo
    ) {
    }
}

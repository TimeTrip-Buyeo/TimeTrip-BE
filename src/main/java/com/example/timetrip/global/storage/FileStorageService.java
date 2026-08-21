package com.example.timetrip.global.storage;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

public interface FileStorageService {

    String storeSelfiePhoto(MultipartFile file);

    String createSelfiePhotoUrl(String objectKey, Long selfiePhotoId);

    Resource loadSelfiePhoto(String objectKey);

    void deleteSelfiePhoto(String objectKey);

    String storeCollagePhoto(byte[] imageBytes);

    String createCollagePhotoUrl(String objectKey, Long collageId);

    Resource loadCollagePhoto(String objectKey);

    void deleteCollagePhoto(String objectKey);

    String storeTimeslipPhoto(MultipartFile file);

    String createTimeslipPhotoUrl(String objectKey, Long timeslipPhotoId);

    Resource loadTimeslipPhoto(String objectKey);

    void deleteTimeslipPhoto(String objectKey);
}

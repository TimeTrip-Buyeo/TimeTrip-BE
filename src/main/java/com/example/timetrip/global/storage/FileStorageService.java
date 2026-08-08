package com.example.timetrip.global.storage;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

public interface FileStorageService {

    String storeSelfiePhoto(MultipartFile file);

    Resource loadSelfiePhoto(String objectKey);

    void deleteSelfiePhoto(String objectKey);

    String storeCollagePhoto(byte[] imageBytes);

    Resource loadCollagePhoto(String objectKey);

    void deleteCollagePhoto(String objectKey);

    String storeTimeslipPhoto(MultipartFile file);

    Resource loadTimeslipPhoto(String objectKey);

    void deleteTimeslipPhoto(String objectKey);
}

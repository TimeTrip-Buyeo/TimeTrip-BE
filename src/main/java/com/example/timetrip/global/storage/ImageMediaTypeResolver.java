package com.example.timetrip.global.storage;

import org.springframework.http.MediaType;

public class ImageMediaTypeResolver {

    private ImageMediaTypeResolver() {
    }

    public static MediaType resolve(String fileName) {
        if (fileName != null && fileName.toLowerCase().endsWith(".png")) {
            return MediaType.IMAGE_PNG;
        }
        return MediaType.IMAGE_JPEG;
    }
}

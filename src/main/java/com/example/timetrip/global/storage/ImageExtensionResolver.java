package com.example.timetrip.global.storage;

import java.util.Optional;
import java.util.function.Supplier;

class ImageExtensionResolver {

    private ImageExtensionResolver() {
    }

    static Optional<String> resolve(String contentType) {
        if ("image/jpeg".equals(contentType)) {
            return Optional.of(".jpg");
        }
        if ("image/png".equals(contentType)) {
            return Optional.of(".png");
        }
        return Optional.empty();
    }

    static String resolveOrThrow(String contentType, Supplier<? extends RuntimeException> errorSupplier) {
        return resolve(contentType).orElseThrow(errorSupplier);
    }
}

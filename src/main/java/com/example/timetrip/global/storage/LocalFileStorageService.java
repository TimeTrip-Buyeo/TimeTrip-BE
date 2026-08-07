package com.example.timetrip.global.storage;

import com.example.timetrip.domain.collage.exception.CollageErrorCode;
import com.example.timetrip.domain.collage.exception.CollageException;
import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.story.exception.TimeslipErrorCode;
import com.example.timetrip.domain.story.exception.TimeslipException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "app.storage.type", havingValue = "local")
public class LocalFileStorageService implements FileStorageService {

    private final Path selfieUploadDir;
    private final Path collageUploadDir;
    private final Path timeslipUploadDir;

    public LocalFileStorageService(
            @Value("${app.storage.local.selfie-dir:${user.dir}/uploads/selfie}") String selfieUploadDir,
            @Value("${app.storage.local.collage-dir:${user.dir}/uploads/collage}") String collageUploadDir,
            @Value("${app.storage.local.timeslip-dir:${user.dir}/uploads/timeslip}") String timeslipUploadDir
    ) {
        this.selfieUploadDir = Path.of(selfieUploadDir).toAbsolutePath().normalize();
        this.collageUploadDir = Path.of(collageUploadDir).toAbsolutePath().normalize();
        this.timeslipUploadDir = Path.of(timeslipUploadDir).toAbsolutePath().normalize();
    }

    @Override
    public String storeSelfiePhoto(MultipartFile file) {
        String extension = resolveExtension(file.getContentType());
        String fileName = UUID.randomUUID() + extension;

        try {
            Files.createDirectories(selfieUploadDir);
            Path destination = selfieUploadDir.resolve(fileName).normalize();

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            return fileName;
        } catch (IOException e) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }
    }

    @Override
    public Resource loadSelfiePhoto(String objectKey) {
        try {
            Path filePath = selfieUploadDir.resolve(objectKey).normalize();
            if (!filePath.startsWith(selfieUploadDir)) {
                throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
            }

            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
            }
            return resource;
        } catch (MalformedURLException e) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }
    }

    @Override
    public void deleteSelfiePhoto(String objectKey) {
        try {
            Path filePath = selfieUploadDir.resolve(objectKey).normalize();
            if (filePath.startsWith(selfieUploadDir)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException ignored) {
        }
    }

    @Override
    public String storeCollagePhoto(byte[] imageBytes) {
        String fileName = UUID.randomUUID() + ".png";

        try {
            Files.createDirectories(collageUploadDir);
            Path destination = collageUploadDir.resolve(fileName).normalize();
            Files.write(destination, imageBytes);
            return fileName;
        } catch (IOException e) {
            throw new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED);
        }
    }

    @Override
    public Resource loadCollagePhoto(String objectKey) {
        try {
            Path filePath = collageUploadDir.resolve(objectKey).normalize();
            if (!filePath.startsWith(collageUploadDir)) {
                throw new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND);
            }

            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND);
            }
            return resource;
        } catch (MalformedURLException e) {
            throw new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND);
        }
    }

    @Override
    public void deleteCollagePhoto(String objectKey) {
        try {
            Path filePath = collageUploadDir.resolve(objectKey).normalize();
            if (filePath.startsWith(collageUploadDir)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException ignored) {
        }
    }

    @Override
    public String storeTimeslipPhoto(MultipartFile file) {
        String extension = resolveTimeslipExtension(file.getContentType());
        String fileName = UUID.randomUUID() + extension;

        try {
            Files.createDirectories(timeslipUploadDir);
            Path destination = timeslipUploadDir.resolve(fileName).normalize();

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            return fileName;
        } catch (IOException e) {
            throw new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO);
        }
    }

    @Override
    public Resource loadTimeslipPhoto(String objectKey) {
        try {
            Path filePath = timeslipUploadDir.resolve(objectKey).normalize();
            if (!filePath.startsWith(timeslipUploadDir)) {
                throw new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND);
            }

            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND);
            }
            return resource;
        } catch (MalformedURLException e) {
            throw new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND);
        }
    }

    @Override
    public void deleteTimeslipPhoto(String objectKey) {
        try {
            Path filePath = timeslipUploadDir.resolve(objectKey).normalize();
            if (filePath.startsWith(timeslipUploadDir)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException ignored) {
        }
    }

    private String resolveTimeslipExtension(String contentType) {
        return ImageExtensionResolver.resolve(contentType)
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO));
    }

    private String resolveExtension(String contentType) {
        return ImageExtensionResolver.resolve(contentType)
                .orElseThrow(() -> new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE));
    }
}

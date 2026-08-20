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
import java.util.function.Supplier;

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
        String extension = ImageExtensionResolver.resolveOrThrow(
                file.getContentType(), () -> new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE));
        return storeFile(selfieUploadDir, file, extension, () -> new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE));
    }

    @Override
    public String createSelfiePhotoUrl(String objectKey, Long selfiePhotoId) {
        return "/api/selfie-photos/" + selfiePhotoId + "/file";
    }

    @Override
    public Resource loadSelfiePhoto(String objectKey) {
        return loadFile(selfieUploadDir, objectKey, () -> new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE));
    }

    @Override
    public void deleteSelfiePhoto(String objectKey) {
        deleteFile(selfieUploadDir, objectKey);
    }

    @Override
    public String storeCollagePhoto(byte[] imageBytes) {
        return storeBytes(collageUploadDir, imageBytes, ".png",
                () -> new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED));
    }

    @Override
    public String createCollagePhotoUrl(String objectKey, Long collageId) {
        return "/api/collages/" + collageId + "/file";
    }

    @Override
    public Resource loadCollagePhoto(String objectKey) {
        return loadFile(collageUploadDir, objectKey, () -> new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND));
    }

    @Override
    public void deleteCollagePhoto(String objectKey) {
        deleteFile(collageUploadDir, objectKey);
    }

    @Override
    public String storeTimeslipPhoto(MultipartFile file) {
        String extension = ImageExtensionResolver.resolveOrThrow(
                file.getContentType(), () -> new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO));
        return storeFile(timeslipUploadDir, file, extension, () -> new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO));
    }

    @Override
    public String createTimeslipPhotoUrl(String objectKey, Long timeslipPhotoId) {
        return "/api/timeslip-photos/" + timeslipPhotoId + "/file";
    }

    @Override
    public Resource loadTimeslipPhoto(String objectKey) {
        return loadFile(timeslipUploadDir, objectKey, () -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));
    }

    @Override
    public void deleteTimeslipPhoto(String objectKey) {
        deleteFile(timeslipUploadDir, objectKey);
    }

    private String storeFile(Path uploadDir, MultipartFile file, String extension, Supplier<? extends RuntimeException> errorSupplier) {
        String fileName = UUID.randomUUID() + extension;
        try {
            Files.createDirectories(uploadDir);
            Path destination = uploadDir.resolve(fileName).normalize();

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            return fileName;
        } catch (IOException e) {
            throw errorSupplier.get();
        }
    }

    private String storeBytes(Path uploadDir, byte[] imageBytes, String extension, Supplier<? extends RuntimeException> errorSupplier) {
        String fileName = UUID.randomUUID() + extension;
        try {
            Files.createDirectories(uploadDir);
            Path destination = uploadDir.resolve(fileName).normalize();
            Files.write(destination, imageBytes);
            return fileName;
        } catch (IOException e) {
            throw errorSupplier.get();
        }
    }

    private Resource loadFile(Path uploadDir, String objectKey, Supplier<? extends RuntimeException> errorSupplier) {
        try {
            Path filePath = uploadDir.resolve(objectKey).normalize();
            if (!filePath.startsWith(uploadDir)) {
                throw errorSupplier.get();
            }

            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw errorSupplier.get();
            }
            return resource;
        } catch (MalformedURLException e) {
            throw errorSupplier.get();
        }
    }

    private void deleteFile(Path uploadDir, String objectKey) {
        try {
            Path filePath = uploadDir.resolve(objectKey).normalize();
            if (filePath.startsWith(uploadDir)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException ignored) {
        }
    }
}

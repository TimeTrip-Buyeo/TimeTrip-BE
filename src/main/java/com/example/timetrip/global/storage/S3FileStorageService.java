package com.example.timetrip.global.storage;

import com.example.timetrip.domain.collage.exception.CollageErrorCode;
import com.example.timetrip.domain.collage.exception.CollageException;
import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.story.exception.TimeslipErrorCode;
import com.example.timetrip.domain.story.exception.TimeslipException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.io.IOException;
import java.time.Duration;
import java.util.UUID;
import java.util.function.Supplier;

@Service
@ConditionalOnProperty(name = "app.storage.type", havingValue = "s3", matchIfMissing = true)
public class S3FileStorageService implements FileStorageService {

    private static final long MAX_PRESIGNED_URL_EXPIRATION_MINUTES = 10_080L;

    private final S3Client s3Client;
    private final S3Presigner s3Presigner;
    private final String bucket;
    private final String selfiePrefix;
    private final String collagePrefix;
    private final String timeslipPrefix;
    private final Duration presignedUrlExpiration;

    public S3FileStorageService(
            S3Client s3Client,
            S3Presigner s3Presigner,
            @Value("${app.storage.s3.bucket}") String bucket,
            @Value("${app.storage.s3.selfie-prefix}") String selfiePrefix,
            @Value("${app.storage.s3.collage-prefix:collage}") String collagePrefix,
            @Value("${app.storage.s3.timeslip-prefix:timeslip}") String timeslipPrefix,
            @Value("${app.storage.s3.presigned-url-expiration-minutes:60}") long presignedUrlExpirationMinutes
    ) {
        this.s3Client = s3Client;
        this.s3Presigner = s3Presigner;
        this.bucket = bucket;
        this.selfiePrefix = normalizePrefix(selfiePrefix);
        this.collagePrefix = normalizePrefix(collagePrefix);
        this.timeslipPrefix = normalizePrefix(timeslipPrefix);
        this.presignedUrlExpiration = Duration.ofMinutes(
                Math.min(MAX_PRESIGNED_URL_EXPIRATION_MINUTES, Math.max(1L, presignedUrlExpirationMinutes))
        );
    }

    @Override
    public String storeSelfiePhoto(MultipartFile file) {
        String extension = ImageExtensionResolver.resolveOrThrow(
                file.getContentType(), () -> new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE));
        String objectKey = selfiePrefix + "/" + UUID.randomUUID() + extension;
        return storeObject(objectKey, file, () -> new SelfieException(SelfieErrorCode.SELFIE_FILE_SAVE_FAILED));
    }

    @Override
    public String createSelfiePhotoUrl(String objectKey, Long selfiePhotoId) {
        return createPresignedGetUrl(objectKey, () -> new SelfieException(SelfieErrorCode.SELFIE_PHOTO_URL_CREATE_FAILED));
    }

    @Override
    public Resource loadSelfiePhoto(String objectKey) {
        return loadObject(objectKey, () -> new SelfieException(SelfieErrorCode.SELFIE_PHOTO_NOT_FOUND));
    }

    @Override
    public void deleteSelfiePhoto(String objectKey) {
        s3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucket).key(objectKey).build());
    }

    @Override
    public String storeCollagePhoto(byte[] imageBytes) {
        String objectKey = collagePrefix + "/" + UUID.randomUUID() + ".png";
        return storeBytes(objectKey, imageBytes, "image/png",
                () -> new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED));
    }

    @Override
    public String createCollagePhotoUrl(String objectKey, Long collageId) {
        return createPresignedGetUrl(objectKey, () -> new CollageException(CollageErrorCode.COLLAGE_PHOTO_URL_CREATE_FAILED));
    }

    @Override
    public Resource loadCollagePhoto(String objectKey) {
        return loadObject(objectKey, () -> new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND));
    }

    @Override
    public void deleteCollagePhoto(String objectKey) {
        deleteObject(objectKey);
    }

    @Override
    public String storeTimeslipPhoto(MultipartFile file) {
        String extension = ImageExtensionResolver.resolveOrThrow(
                file.getContentType(), () -> new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO));
        String objectKey = timeslipPrefix + "/" + UUID.randomUUID() + extension;
        return storeObject(objectKey, file, () -> new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO));
    }

    @Override
    public String createTimeslipPhotoUrl(String objectKey, Long timeslipPhotoId) {
        return createPresignedGetUrl(objectKey, () -> new TimeslipException(TimeslipErrorCode.TIMESLIP_PHOTO_URL_CREATE_FAILED));
    }

    @Override
    public Resource loadTimeslipPhoto(String objectKey) {
        return loadObject(objectKey, () -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));
    }

    @Override
    public void deleteTimeslipPhoto(String objectKey) {
        deleteObject(objectKey);
    }

    private String storeObject(String objectKey, MultipartFile file, Supplier<? extends RuntimeException> errorSupplier) {
        try {
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .contentType(file.getContentType())
                    .contentLength(file.getSize())
                    .build();

            s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
            return objectKey;
        } catch (IOException | S3Exception e) {
            throw errorSupplier.get();
        }
    }

    private String storeBytes(String objectKey, byte[] imageBytes, String contentType, Supplier<? extends RuntimeException> errorSupplier) {
        try {
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .contentType(contentType)
                    .contentLength((long) imageBytes.length)
                    .build();

            s3Client.putObject(request, RequestBody.fromBytes(imageBytes));
            return objectKey;
        } catch (S3Exception e) {
            throw errorSupplier.get();
        }
    }

    private Resource loadObject(String objectKey, Supplier<? extends RuntimeException> errorSupplier) {
        try {
            GetObjectRequest request = GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .build();
            byte[] bytes = s3Client.getObject(request, ResponseTransformer.toBytes()).asByteArray();
            return new ByteArrayResource(bytes) {
                @Override
                public String getFilename() {
                    return objectKey;
                }
            };
        } catch (S3Exception e) {
            throw errorSupplier.get();
        }
    }

    private String createPresignedGetUrl(String objectKey, Supplier<? extends RuntimeException> errorSupplier) {
        try {
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .build();
            GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                    .signatureDuration(presignedUrlExpiration)
                    .getObjectRequest(getObjectRequest)
                    .build();

            return s3Presigner.presignGetObject(presignRequest).url().toString();
        } catch (SdkException e) {
            throw errorSupplier.get();
        }
    }

    private void deleteObject(String objectKey) {
        try {
            DeleteObjectRequest request = DeleteObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .build();
            s3Client.deleteObject(request);
        } catch (S3Exception ignored) {
        }
    }

    private String normalizePrefix(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            return "selfie";
        }
        return prefix.replaceAll("^/+", "").replaceAll("/+$", "");
    }
}

package com.example.timetrip.global.storage;

import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.io.IOException;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "app.storage.type", havingValue = "s3", matchIfMissing = true)
public class S3FileStorageService implements FileStorageService {

    private final S3Client s3Client;
    private final String bucket;
    private final String selfiePrefix;

    public S3FileStorageService(
            S3Client s3Client,
            @Value("${app.storage.s3.bucket}") String bucket,
            @Value("${app.storage.s3.selfie-prefix}") String selfiePrefix
    ) {
        this.s3Client = s3Client;
        this.bucket = bucket;
        this.selfiePrefix = normalizePrefix(selfiePrefix);
    }

    @Override
    public String storeSelfiePhoto(MultipartFile file) {
        String objectKey = selfiePrefix + "/" + UUID.randomUUID() + resolveExtension(file.getContentType());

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
            throw new SelfieException(SelfieErrorCode.SELFIE_FILE_SAVE_FAILED);
        }
    }

    @Override
    public Resource loadSelfiePhoto(String objectKey) {
        try {
            GetObjectRequest request = GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .build();
            byte[] bytes = s3Client.getObject(request, software.amazon.awssdk.core.sync.ResponseTransformer.toBytes()).asByteArray();
            return new ByteArrayResource(bytes) {
                @Override
                public String getFilename() {
                    return objectKey;
                }
            };
        } catch (S3Exception e) {
            throw new SelfieException(SelfieErrorCode.SELFIE_PHOTO_NOT_FOUND);
        }
    }

    @Override
    public void deleteSelfiePhoto(String objectKey) {
        try {
            DeleteObjectRequest request = DeleteObjectRequest.builder()
                    .bucket(bucket)
                    .key(objectKey)
                    .build();
            s3Client.deleteObject(request);
        } catch (S3Exception ignored) {
        }
    }

    private String resolveExtension(String contentType) {
        if ("image/jpeg".equals(contentType)) {
            return ".jpg";
        }
        if ("image/png".equals(contentType)) {
            return ".png";
        }
        throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
    }

    private String normalizePrefix(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            return "selfie";
        }
        return prefix.replaceAll("^/+", "").replaceAll("/+$", "");
    }
}

package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.converter.CollageConverter;
import com.example.timetrip.domain.collage.dto.CollageRequestDTO;
import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.CollageErrorCode;
import com.example.timetrip.domain.collage.exception.CollageException;
import com.example.timetrip.domain.collage.repository.FrameRepository;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CollageCommandServiceImpl implements CollageCommandService {

    private static final int COLLAGE_PHOTO_COUNT = 3;
    private static final int SLOT_WIDTH = 600;
    private static final int SLOT_HEIGHT = 800;
    private static final int SLOT_GAP = 8;

    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FrameRepository frameRepository;
    private final FileStorageService fileStorageService;
    private final CollagePersistenceService collagePersistenceService;
    private final String frameAdminKey;

    public CollageCommandServiceImpl(
            SelfiePhotoRepository selfiePhotoRepository,
            FrameRepository frameRepository,
            FileStorageService fileStorageService,
            CollagePersistenceService collagePersistenceService,
            @Value("${app.admin.frame-key:}") String frameAdminKey
    ) {
        this.selfiePhotoRepository = selfiePhotoRepository;
        this.frameRepository = frameRepository;
        this.fileStorageService = fileStorageService;
        this.collagePersistenceService = collagePersistenceService;
        this.frameAdminKey = frameAdminKey;
    }

    @Override
    public CollageResponseDTO.CollageCreateResponse create(
            User user,
            CollageRequestDTO.CollageCreateRequest request
    ) {
        List<SelfiePhoto> orderedSelfiePhotos = resolveOrderedSelfiePhotos(user, request.selfiePhotoIds());
        Frame frame = resolveFrame(request.frameId());

        byte[] composedImage = composeCollageImage(orderedSelfiePhotos);
        String resultImageUrl = fileStorageService.storeCollagePhoto(composedImage);

        try {
            Collage collage = collagePersistenceService.save(user, frame, resultImageUrl, orderedSelfiePhotos);
            return CollageConverter.toCollageCreateResponse(
                    collage,
                    fileStorageService.createCollagePhotoUrl(collage.getResultImageUrl(), collage.getId())
            );
        } catch (RuntimeException e) {
            fileStorageService.deleteCollagePhoto(resultImageUrl);
            throw e;
        }
    }

    @Override
    public CollageResponseDTO.FrameResponse createFrame(String adminKey, CollageRequestDTO.FrameCreateRequest request) {
        if (!isValidAdminKey(adminKey)) {
            throw new CollageException(CollageErrorCode.FRAME_ADMIN_ACCESS_DENIED);
        }
        validateFrameImageUrl(request.frameImageUrl());

        Frame frame = frameRepository.save(Frame.builder()
                .name(request.name())
                .frameImageUrl(request.frameImageUrl())
                .build());

        return CollageConverter.toFrameResponse(frame);
    }

    private boolean isValidAdminKey(String adminKey) {
        if (frameAdminKey.isBlank() || adminKey == null) {
            return false;
        }
        return MessageDigest.isEqual(
                frameAdminKey.getBytes(StandardCharsets.UTF_8),
                adminKey.getBytes(StandardCharsets.UTF_8)
        );
    }

    private void validateFrameImageUrl(String frameImageUrl) {
        if (frameImageUrl == null || frameImageUrl.isBlank()) {
            throw new CollageException(CollageErrorCode.INVALID_FRAME_IMAGE_URL);
        }

        try {
            String scheme = new URI(frameImageUrl).getScheme();
            if (scheme == null || !(scheme.equals("http") || scheme.equals("https"))) {
                throw new CollageException(CollageErrorCode.INVALID_FRAME_IMAGE_URL);
            }
        } catch (URISyntaxException e) {
            throw new CollageException(CollageErrorCode.INVALID_FRAME_IMAGE_URL);
        }
    }

    private List<SelfiePhoto> resolveOrderedSelfiePhotos(User user, List<Long> selfiePhotoIds) {
        if (selfiePhotoIds == null
                || selfiePhotoIds.size() != COLLAGE_PHOTO_COUNT
                || selfiePhotoIds.stream().distinct().count() != COLLAGE_PHOTO_COUNT) {
            throw new CollageException(CollageErrorCode.COLLAGE_PHOTO_COUNT_INVALID);
        }

        List<SelfiePhoto> found = selfiePhotoRepository.findAllByIdInWithUser(selfiePhotoIds);
        Map<Long, SelfiePhoto> selfiePhotoById = new LinkedHashMap<>();
        for (SelfiePhoto selfiePhoto : found) {
            selfiePhotoById.put(selfiePhoto.getId(), selfiePhoto);
        }

        return selfiePhotoIds.stream()
                .map(id -> {
                    SelfiePhoto selfiePhoto = selfiePhotoById.get(id);
                    if (selfiePhoto == null) {
                        throw new CollageException(CollageErrorCode.COLLAGE_SELFIE_PHOTO_NOT_FOUND);
                    }
                    if (!selfiePhoto.getUser().getId().equals(user.getId())) {
                        throw new CollageException(CollageErrorCode.COLLAGE_SELFIE_PHOTO_ACCESS_DENIED);
                    }
                    return selfiePhoto;
                })
                .toList();
    }

    private Frame resolveFrame(Long frameId) {
        if (frameId == null) {
            return null;
        }
        return frameRepository.findById(frameId)
                .orElseThrow(() -> new CollageException(CollageErrorCode.FRAME_NOT_FOUND));
    }

    private byte[] composeCollageImage(List<SelfiePhoto> selfiePhotos) {
        int height = selfiePhotos.size() * SLOT_HEIGHT + (selfiePhotos.size() - 1) * SLOT_GAP;
        BufferedImage canvas = new BufferedImage(SLOT_WIDTH, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D graphics = canvas.createGraphics();
        try {
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, SLOT_WIDTH, height);
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

            int y = 0;
            for (SelfiePhoto selfiePhoto : selfiePhotos) {
                BufferedImage source = readSelfiePhoto(selfiePhoto);
                BufferedImage cropped = cropToFill(source, SLOT_WIDTH, SLOT_HEIGHT);
                graphics.drawImage(cropped, 0, y, null);
                y += SLOT_HEIGHT + SLOT_GAP;
            }
        } finally {
            graphics.dispose();
        }

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImageIO.write(canvas, "png", out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED);
        }
    }

    private BufferedImage readSelfiePhoto(SelfiePhoto selfiePhoto) {
        Resource resource = fileStorageService.loadSelfiePhoto(selfiePhoto.getPhotoUrl());
        try {
            BufferedImage image = ImageIO.read(resource.getInputStream());
            if (image == null) {
                throw new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED);
            }
            return image;
        } catch (IOException e) {
            throw new CollageException(CollageErrorCode.COLLAGE_IMAGE_COMPOSITION_FAILED);
        }
    }

    private BufferedImage cropToFill(BufferedImage source, int targetWidth, int targetHeight) {
        double scale = Math.max((double) targetWidth / source.getWidth(), (double) targetHeight / source.getHeight());
        int scaledWidth = Math.max(targetWidth, (int) Math.ceil(source.getWidth() * scale));
        int scaledHeight = Math.max(targetHeight, (int) Math.ceil(source.getHeight() * scale));

        BufferedImage scaled = new BufferedImage(scaledWidth, scaledHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = scaled.createGraphics();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            graphics.drawImage(source, 0, 0, scaledWidth, scaledHeight, null);
        } finally {
            graphics.dispose();
        }

        int x = (scaledWidth - targetWidth) / 2;
        int y = (scaledHeight - targetHeight) / 2;
        return scaled.getSubimage(x, y, targetWidth, targetHeight);
    }
}

package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.converter.CollageConverter;
import com.example.timetrip.domain.collage.dto.CollageRequestDTO;
import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.CollagePhoto;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.CollageErrorCode;
import com.example.timetrip.domain.collage.exception.CollageException;
import com.example.timetrip.domain.collage.repository.CollagePhotoRepository;
import com.example.timetrip.domain.collage.repository.CollageRepository;
import com.example.timetrip.domain.collage.repository.FrameRepository;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CollageCommandServiceImpl implements CollageCommandService {

    private static final int COLLAGE_PHOTO_COUNT = 3;
    private static final int SLOT_WIDTH = 600;
    private static final int SLOT_HEIGHT = 800;
    private static final int SLOT_GAP = 8;

    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FrameRepository frameRepository;
    private final CollageRepository collageRepository;
    private final CollagePhotoRepository collagePhotoRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional
    public CollageResponseDTO.CollageCreateResponse create(
            User user,
            CollageRequestDTO.CollageCreateRequest request
    ) {
        List<SelfiePhoto> orderedSelfiePhotos = resolveOrderedSelfiePhotos(user, request.selfiePhotoIds());
        Frame frame = resolveFrame(request.frameId());

        byte[] composedImage = composeCollageImage(orderedSelfiePhotos);
        String resultImageUrl = fileStorageService.storeCollagePhoto(composedImage);

        Collage collage;
        try {
            collage = collageRepository.saveAndFlush(Collage.builder()
                    .user(user)
                    .frame(frame)
                    .frameImageUrl(frame == null ? null : frame.getFrameImageUrl())
                    .resultImageUrl(resultImageUrl)
                    .createdAt(LocalDateTime.now())
                    .build());

            for (int i = 0; i < orderedSelfiePhotos.size(); i++) {
                collagePhotoRepository.save(CollagePhoto.builder()
                        .collage(collage)
                        .selfiePhoto(orderedSelfiePhotos.get(i))
                        .slotNumber((byte) (i + 1))
                        .build());
            }
        } catch (RuntimeException e) {
            fileStorageService.deleteCollagePhoto(resultImageUrl);
            throw e;
        }

        return CollageConverter.toCollageCreateResponse(collage);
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

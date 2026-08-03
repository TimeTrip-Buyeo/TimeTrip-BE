package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.converter.SelfiePhotoConverter;
import com.example.timetrip.domain.collage.dto.SelfiePhotoRequestDTO;
import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.CollectionItemPoseRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.exception.UserErrorCode;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.global.storage.FileStorageService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SelfiePhotoCommandServiceImpl implements SelfiePhotoCommandService {

    private final SpotRepository spotRepository;
    private final StoryRepository storyRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final CollectionItemPoseRepository collectionItemPoseRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FileStorageService fileStorageService;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public SelfiePhotoResponseDTO.SelfiePhotoSaveResponse save(
            User user,
            SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request
    ) {
        validateImageFile(request.photo());

        Spot spot = spotRepository.findById(request.spotId())
                .orElseThrow(() -> new SpotException(SpotErrorCode.SPOT_NOT_FOUND));
        Story story = storyRepository.findById(request.storyId())
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));
        CollectionItem collectionItem = collectionItemRepository
                .findByIdAndSpotIdAndStoryId(request.collectionItemId(), request.spotId(), request.storyId())
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));
        CollectionItemPose collectionItemPose = findCollectionItemPose(request.poseId(), collectionItem.getId());

        UserCollection userCollection = getOrCreateUserCollection(user.getId(), collectionItem);

        String photoUrl = fileStorageService.storeSelfiePhoto(request.photo());
        SelfiePhoto selfiePhoto;
        try {
            selfiePhoto = selfiePhotoRepository.saveAndFlush(SelfiePhoto.builder()
                    .user(user)
                    .userCollection(userCollection)
                    .collectionItemPose(collectionItemPose)
                    .photoUrl(photoUrl)
                    .takenAt(LocalDateTime.now())
                    .build());
        } catch (RuntimeException e) {
            fileStorageService.deleteSelfiePhoto(photoUrl);
            throw e;
        }

        return SelfiePhotoConverter.toSelfiePhotoSaveResponse(
                selfiePhoto,
                spot,
                story,
                collectionItem,
                collectionItemPose,
                user.getLanguage()
        );
    }

    private CollectionItemPose findCollectionItemPose(Long poseId, Long collectionItemId) {
        if (poseId == null) {
            return null;
        }

        return collectionItemPoseRepository.findByIdAndCollectionItemId(poseId, collectionItemId)
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_POSE_NOT_FOUND));
    }

    private UserCollection getOrCreateUserCollection(Long userId, CollectionItem collectionItem) {
        User lockedUser = entityManager.find(User.class, userId, LockModeType.PESSIMISTIC_WRITE);
        if (lockedUser == null) {
            throw new UserException(UserErrorCode.USER_NOT_FOUND);
        }

        return userCollectionRepository
                .findFirstByUserIdAndCollectionItemId(userId, collectionItem.getId())
                .orElseGet(() -> userCollectionRepository.save(UserCollection.builder()
                        .user(lockedUser)
                        .collectionItem(collectionItem)
                        .acquiredAt(LocalDateTime.now())
                        .build()));
    }

    private void validateImageFile(MultipartFile photo) {
        if (photo == null || photo.isEmpty()) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }

        String contentType = photo.getContentType();
        if (!"image/jpeg".equals(contentType) && !"image/png".equals(contentType)) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }

        try {
            byte[] bytes = photo.getBytes();
            if (("image/jpeg".equals(contentType) && !hasJpegSignature(bytes))
                    || ("image/png".equals(contentType) && !hasPngSignature(bytes))) {
                throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
            }

            BufferedImage image = ImageIO.read(photo.getInputStream());
            if (image == null || image.getWidth() <= 0 || image.getHeight() <= 0) {
                throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
            }
        } catch (IOException e) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }
    }

    private boolean hasJpegSignature(byte[] bytes) {
        return bytes.length >= 3
                && (bytes[0] & 0xFF) == 0xFF
                && (bytes[1] & 0xFF) == 0xD8
                && (bytes[2] & 0xFF) == 0xFF;
    }

    private boolean hasPngSignature(byte[] bytes) {
        return bytes.length >= 8
                && (bytes[0] & 0xFF) == 0x89
                && bytes[1] == 0x50
                && bytes[2] == 0x4E
                && bytes[3] == 0x47
                && bytes[4] == 0x0D
                && bytes[5] == 0x0A
                && bytes[6] == 0x1A
                && bytes[7] == 0x0A;
    }
}

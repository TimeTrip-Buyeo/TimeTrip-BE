package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.converter.SelfiePhotoConverter;
import com.example.timetrip.domain.collage.dto.SelfiePhotoRequestDTO;
import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SelfiePhotoCommandServiceImpl implements SelfiePhotoCommandService {

    private final SpotRepository spotRepository;
    private final StoryRepository storyRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FileStorageService fileStorageService;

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
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));
        CollectionItem collectionItem = collectionItemRepository
                .findByIdAndSpotIdAndStoryId(request.collectionItemId(), request.spotId(), request.storyId())
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));

        UserCollection userCollection = userCollectionRepository
                .findFirstByUserIdAndCollectionItemId(user.getId(), collectionItem.getId())
                .orElseGet(() -> userCollectionRepository.save(UserCollection.builder()
                        .user(user)
                        .collectionItem(collectionItem)
                        .acquiredAt(LocalDateTime.now())
                        .build()));

        String photoUrl = fileStorageService.storeSelfiePhoto(request.photo());
        SelfiePhoto selfiePhoto = selfiePhotoRepository.save(SelfiePhoto.builder()
                .user(user)
                .userCollection(userCollection)
                .photoUrl(photoUrl)
                .takenAt(LocalDateTime.now())
                .build());

        return SelfiePhotoConverter.toSelfiePhotoSaveResponse(
                selfiePhoto,
                spot,
                story,
                collectionItem,
                user.getLanguage()
        );
    }

    private void validateImageFile(MultipartFile photo) {
        if (photo == null || photo.isEmpty()) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }

        String contentType = photo.getContentType();
        if (!"image/jpeg".equals(contentType) && !"image/png".equals(contentType)) {
            throw new SelfieException(SelfieErrorCode.INVALID_IMAGE_FILE);
        }
    }
}

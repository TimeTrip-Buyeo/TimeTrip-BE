package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.album.service.query.AlbumQueryServiceImpl;
import com.example.timetrip.domain.collage.dto.SelfiePhotoRequestDTO;
import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.collage.repository.CollagePhotoRepository;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collage.service.query.CollageQueryServiceImpl;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemPoseRepository;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SelfiePhotoCommandServiceImplTest {

    @Mock
    private SpotRepository spotRepository;
    @Mock
    private StoryRepository storyRepository;
    @Mock
    private CollectionItemRepository collectionItemRepository;
    @Mock
    private CollectionItemPoseRepository collectionItemPoseRepository;
    @Mock
    private UserCollectionRepository userCollectionRepository;
    @Mock
    private SelfiePhotoRepository selfiePhotoRepository;
    @Mock
    private CollagePhotoRepository collagePhotoRepository;
    @Mock
    private FileStorageService fileStorageService;

    @InjectMocks
    private SelfiePhotoCommandServiceImpl selfiePhotoCommandService;

    private final User user = User.builder().id(1L).build();

    @Test
    void delete_removesPhotoFromAlbumAndCollageSelection() {
        Spot spot = Spot.builder().id(1L).nameKo("장소").build();
        CollectionItem item = CollectionItem.builder().id(10L).nameKo("인물").spot(spot).build();
        UserCollection acquired = UserCollection.builder().collectionItem(item).build();
        SelfiePhoto photo = SelfiePhoto.builder().id(42L).user(user).userCollection(acquired)
                .photoUrl("selfie/photo.png").build();
        List<SelfiePhoto> rows = new ArrayList<>(List.of(photo));
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(selfiePhotoRepository.findByIdWithUser(42L)).thenReturn(Optional.of(photo));
        when(selfiePhotoRepository.findAllByUserIdAndCollectionItemIdWithAlbumData(1L, 10L))
                .thenAnswer(invocation -> List.copyOf(rows));
        when(selfiePhotoRepository.findAllByUserIdWithAlbumData(1L))
                .thenAnswer(invocation -> List.copyOf(rows));
        when(fileStorageService.createSelfiePhotoUrl("selfie/photo.png", 42L)).thenReturn("/photo");
        doAnswer(invocation -> {
            rows.remove(photo);
            return null;
        }).when(selfiePhotoRepository).delete(photo);

        var album = new AlbumQueryServiceImpl(collectionItemRepository, selfiePhotoRepository, fileStorageService);
        var collage = new CollageQueryServiceImpl(selfiePhotoRepository, null, collagePhotoRepository, null,
                fileStorageService);
        assertThat(album.getPhotos(user, 10L, "ko").photos()).hasSize(1);
        assertThat(collage.getSelfiePhotoOptions(user, null, null, "ko").selfiePhotos()).hasSize(1);

        TransactionSynchronizationManager.initSynchronization();
        try {
            selfiePhotoCommandService.delete(user, 42L);
            verify(collagePhotoRepository).deleteAllBySelfiePhotoId(42L);
            verify(fileStorageService, never()).deleteSelfiePhoto(any());
            assertThat(album.getPhotos(user, 10L, "ko").photos()).isEmpty();
            assertThat(collage.getSelfiePhotoOptions(user, null, null, "ko").selfiePhotos()).isEmpty();
            TransactionSynchronizationManager.getSynchronizations().forEach(TransactionSynchronization::afterCommit);
            verify(fileStorageService).deleteSelfiePhoto("selfie/photo.png");
        } finally {
            TransactionSynchronizationManager.clearSynchronization();
        }
    }

    @Test
    void delete_rejectsAnotherUsersPhoto() {
        SelfiePhoto photo = SelfiePhoto.builder().id(42L).user(User.builder().id(2L).build()).build();
        when(selfiePhotoRepository.findByIdWithUser(42L)).thenReturn(Optional.of(photo));

        assertThatThrownBy(() -> selfiePhotoCommandService.delete(user, 42L))
                .isInstanceOf(SelfieException.class);
        verify(selfiePhotoRepository, never()).delete(any());
        verifyNoInteractions(collagePhotoRepository, fileStorageService);
    }

    @Test
    void save_throwsCollectionItemNotAcquired_whenItemNotYetAcquired() {
        // 셀카는 획득 수단이 아니라 "이미 획득한 아이템만 촬영 가능"한 자격 조건이므로,
        // 오디오가이드로 먼저 획득하지 않은 아이템에 대해 셀카를 저장하려 하면 실패해야 한다.
        Spot spot = Spot.builder().id(1L).build();
        Story story = Story.builder().id(1L).spot(spot).build();
        CollectionItem item = CollectionItem.builder().id(10L).nameKo("아이템").build();

        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(storyRepository.findById(1L)).thenReturn(Optional.of(story));
        when(collectionItemRepository.findByIdAndSpotIdAndStoryId(10L, 1L, 1L))
                .thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L))
                .thenReturn(Optional.empty());

        SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request = new SelfiePhotoRequestDTO.SelfiePhotoSaveRequest(
                1L, 10L, null, 1L, validPngPhoto()
        );

        assertThatThrownBy(() -> selfiePhotoCommandService.save(user, request))
                .isInstanceOf(CollectionException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollectionErrorCode.COLLECTION_ITEM_NOT_ACQUIRED);

        verify(fileStorageService, never()).storeSelfiePhoto(any());
        verify(selfiePhotoRepository, never()).saveAndFlush(any());
    }

    @Test
    void save_succeeds_whenItemAlreadyAcquired() {
        Spot spot = Spot.builder().id(1L).nameKo("스팟").build();
        Story story = Story.builder().id(1L).spot(spot).titleKo("스토리").build();
        CollectionItem item = CollectionItem.builder().id(10L).nameKo("아이템").build();
        UserCollection userCollection = UserCollection.builder().id(100L).user(user).collectionItem(item).build();

        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(storyRepository.findById(1L)).thenReturn(Optional.of(story));
        when(collectionItemRepository.findByIdAndSpotIdAndStoryId(10L, 1L, 1L))
                .thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L))
                .thenReturn(Optional.of(userCollection));
        when(fileStorageService.storeSelfiePhoto(any())).thenReturn("selfie/stored.png");
        when(selfiePhotoRepository.saveAndFlush(any())).thenAnswer(invocation -> {
            SelfiePhoto toSave = invocation.getArgument(0);
            return SelfiePhoto.builder()
                    .id(500L)
                    .user(toSave.getUser())
                    .userCollection(toSave.getUserCollection())
                    .collectionItemPose(toSave.getCollectionItemPose())
                    .photoUrl(toSave.getPhotoUrl())
                    .takenAt(toSave.getTakenAt())
                    .build();
        });
        when(fileStorageService.createSelfiePhotoUrl("selfie/stored.png", 500L))
                .thenReturn("https://signed.example.com/selfie-500");

        SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request = new SelfiePhotoRequestDTO.SelfiePhotoSaveRequest(
                1L, 10L, null, 1L, validPngPhoto()
        );

        SelfiePhotoResponseDTO.SelfiePhotoSaveResponse response = selfiePhotoCommandService.save(user, request);

        assertThat(response.selfiePhotoId()).isEqualTo(500L);
        assertThat(response.photoUrl()).isEqualTo("https://signed.example.com/selfie-500");
        verify(userCollectionRepository, never()).save(any());
    }

    @Test
    void save_deletesStoredFileWhenPhotoUrlCreationFails() {
        Spot spot = Spot.builder().id(1L).nameKo("스팟").build();
        Story story = Story.builder().id(1L).spot(spot).titleKo("스토리").build();
        CollectionItem item = CollectionItem.builder().id(10L).nameKo("아이템").build();
        UserCollection userCollection = UserCollection.builder().id(100L).user(user).collectionItem(item).build();

        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(storyRepository.findById(1L)).thenReturn(Optional.of(story));
        when(collectionItemRepository.findByIdAndSpotIdAndStoryId(10L, 1L, 1L))
                .thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L))
                .thenReturn(Optional.of(userCollection));
        when(fileStorageService.storeSelfiePhoto(any())).thenReturn("selfie/stored.png");
        when(selfiePhotoRepository.saveAndFlush(any())).thenAnswer(invocation -> {
            SelfiePhoto toSave = invocation.getArgument(0);
            return SelfiePhoto.builder()
                    .id(500L)
                    .user(toSave.getUser())
                    .userCollection(toSave.getUserCollection())
                    .photoUrl(toSave.getPhotoUrl())
                    .takenAt(toSave.getTakenAt())
                    .build();
        });
        when(fileStorageService.createSelfiePhotoUrl("selfie/stored.png", 500L))
                .thenThrow(new RuntimeException("presign failed"));

        SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request = new SelfiePhotoRequestDTO.SelfiePhotoSaveRequest(
                1L, 10L, null, 1L, validPngPhoto()
        );

        assertThatThrownBy(() -> selfiePhotoCommandService.save(user, request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("presign failed");

        verify(fileStorageService).deleteSelfiePhoto("selfie/stored.png");
    }

    private MultipartFile validPngPhoto() {
        try {
            BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_RGB);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImageIO.write(image, "png", out);
            return new MockMultipartFile("photo", "a.png", "image/png", out.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

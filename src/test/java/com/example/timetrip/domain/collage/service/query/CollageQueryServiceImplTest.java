package com.example.timetrip.domain.collage.service.query;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CollageQueryServiceImplTest {

    @Mock
    private SelfiePhotoRepository selfiePhotoRepository;
    @Mock
    private CollageRepository collageRepository;
    @Mock
    private CollagePhotoRepository collagePhotoRepository;
    @Mock
    private FrameRepository frameRepository;
    @Mock
    private FileStorageService fileStorageService;

    @InjectMocks
    private CollageQueryServiceImpl collageQueryService;

    private final User user = User.builder().id(1L).build();

    @Test
    void getSelfiePhotoOptions_withCollectionItemId_takesPriorityOverSpotId() {
        when(selfiePhotoRepository.findAllByUserIdAndCollectionItemIdWithAlbumData(1L, 10L)).thenReturn(List.of());

        collageQueryService.getSelfiePhotoOptions(user, 10L, 20L, "ko");

        verify(selfiePhotoRepository).findAllByUserIdAndCollectionItemIdWithAlbumData(1L, 10L);
        verify(selfiePhotoRepository, never()).findAllByUserIdAndSpotIdWithAlbumData(anyLong(), anyLong());
        verify(selfiePhotoRepository, never()).findAllByUserIdWithAlbumData(anyLong());
    }

    @Test
    void getSelfiePhotoOptions_withSpotIdOnly_usesSpotFilter() {
        when(selfiePhotoRepository.findAllByUserIdAndSpotIdWithAlbumData(1L, 20L)).thenReturn(List.of());

        collageQueryService.getSelfiePhotoOptions(user, null, 20L, "ko");

        verify(selfiePhotoRepository).findAllByUserIdAndSpotIdWithAlbumData(1L, 20L);
        verify(selfiePhotoRepository, never()).findAllByUserIdWithAlbumData(anyLong());
    }

    @Test
    void getSelfiePhotoOptions_withNoFilters_usesDefaultQuery() {
        when(selfiePhotoRepository.findAllByUserIdWithAlbumData(1L)).thenReturn(List.of());

        collageQueryService.getSelfiePhotoOptions(user, null, null, "ko");

        verify(selfiePhotoRepository).findAllByUserIdWithAlbumData(1L);
    }

    @Test
    void getCollages_mapsRepositoryResultToSummaries() {
        Collage collage = Collage.builder().id(5L).resultImageUrl("k.png").createdAt(LocalDateTime.now()).build();
        when(collageRepository.findAllByUserIdOrderByCreatedAtDesc(1L)).thenReturn(List.of(collage));

        CollageResponseDTO.CollageListResponse response = collageQueryService.getCollages(user);

        assertThat(response.collages()).hasSize(1);
        assertThat(response.collages().get(0).collageId()).isEqualTo(5L);
    }

    @Test
    void getCollageDetail_success_returnsPhotosFromRepository() {
        Collage collage = Collage.builder().id(7L).user(user).resultImageUrl("k.png").createdAt(LocalDateTime.now()).build();
        SelfiePhoto photo = SelfiePhoto.builder().id(1L).photoUrl("a.jpg").takenAt(LocalDateTime.now()).build();
        CollagePhoto collagePhoto = CollagePhoto.builder().collage(collage).selfiePhoto(photo).slotNumber((byte) 1).build();
        when(collageRepository.findByIdWithUser(7L)).thenReturn(Optional.of(collage));
        when(collagePhotoRepository.findAllByCollageIdOrderBySlotNumberAsc(7L)).thenReturn(List.of(collagePhoto));

        CollageResponseDTO.CollageDetailResponse response = collageQueryService.getCollageDetail(user, 7L);

        assertThat(response.collageId()).isEqualTo(7L);
        assertThat(response.photos()).hasSize(1);
        assertThat(response.photos().get(0).selfiePhotoId()).isEqualTo(1L);
    }

    @Test
    void getCollageDetail_throwsWhenCollageNotFound() {
        when(collageRepository.findByIdWithUser(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> collageQueryService.getCollageDetail(user, 99L))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_NOT_FOUND);
    }

    @Test
    void getCollageDetail_throwsWhenCollageBelongsToAnotherUser() {
        User owner = User.builder().id(2L).build();
        Collage collage = Collage.builder().id(7L).user(owner).resultImageUrl("k.png").createdAt(LocalDateTime.now()).build();
        when(collageRepository.findByIdWithUser(7L)).thenReturn(Optional.of(collage));

        assertThatThrownBy(() -> collageQueryService.getCollageDetail(user, 7L))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_ACCESS_DENIED);
    }

    @Test
    void getFrames_mapsRepositoryResultInOrder() {
        Frame frame1 = Frame.builder().id(1L).name("클래식").frameImageUrl("classic.png").build();
        Frame frame2 = Frame.builder().id(2L).name("네온").frameImageUrl("neon.png").build();
        when(frameRepository.findAllByOrderByIdAsc()).thenReturn(List.of(frame1, frame2));

        CollageResponseDTO.FrameListResponse response = collageQueryService.getFrames();

        assertThat(response.frames()).hasSize(2);
        assertThat(response.frames().get(0).frameId()).isEqualTo(1L);
        assertThat(response.frames().get(1).frameId()).isEqualTo(2L);
    }

    @Test
    void getFile_success_loadsUsingCollageResultImageUrl() {
        Collage collage = Collage.builder().id(7L).user(user).resultImageUrl("stored-key.png").createdAt(LocalDateTime.now()).build();
        Resource resource = new ByteArrayResource(new byte[0]);
        when(collageRepository.findByIdWithUser(7L)).thenReturn(Optional.of(collage));
        when(fileStorageService.loadCollagePhoto("stored-key.png")).thenReturn(resource);

        Resource result = collageQueryService.getFile(user, 7L);

        assertThat(result).isSameAs(resource);
    }

    @Test
    void getFile_throwsWhenCollageBelongsToAnotherUser() {
        User owner = User.builder().id(2L).build();
        Collage collage = Collage.builder().id(7L).user(owner).resultImageUrl("k.png").createdAt(LocalDateTime.now()).build();
        when(collageRepository.findByIdWithUser(7L)).thenReturn(Optional.of(collage));

        assertThatThrownBy(() -> collageQueryService.getFile(user, 7L))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_ACCESS_DENIED);

        verify(fileStorageService, never()).loadCollagePhoto(anyString());
    }
}

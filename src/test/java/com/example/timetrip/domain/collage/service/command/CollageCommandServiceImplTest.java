package com.example.timetrip.domain.collage.service.command;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CollageCommandServiceImplTest {

    @Mock
    private SelfiePhotoRepository selfiePhotoRepository;
    @Mock
    private FrameRepository frameRepository;
    @Mock
    private FileStorageService fileStorageService;
    @Mock
    private CollagePersistenceService collagePersistenceService;

    private static final String ADMIN_KEY = "test-admin-key";

    private CollageCommandServiceImpl collageCommandService;

    private final User user = User.builder().id(1L).build();

    @BeforeEach
    void setUp() {
        collageCommandService = new CollageCommandServiceImpl(
                selfiePhotoRepository, frameRepository, fileStorageService, collagePersistenceService, ADMIN_KEY);
    }

    @Test
    void create_throwsWhenSelfiePhotoIdsIsNull() {
        CollageRequestDTO.CollageCreateRequest request = new CollageRequestDTO.CollageCreateRequest(null, null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_PHOTO_COUNT_INVALID);
    }

    @Test
    void create_throwsWhenSelfiePhotoIdsCountIsNotThree() {
        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L), null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_PHOTO_COUNT_INVALID);
    }

    @Test
    void create_throwsWhenSelfiePhotoIdsHaveDuplicates() {
        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 1L, 2L), null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_PHOTO_COUNT_INVALID);
    }

    @Test
    void create_throwsWhenSelfiePhotoNotFound() {
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList()))
                .thenReturn(List.of(selfiePhoto(1L, user), selfiePhoto(2L, user)));

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_SELFIE_PHOTO_NOT_FOUND);
    }

    @Test
    void create_throwsWhenSelfiePhotoBelongsToAnotherUser() {
        User otherUser = User.builder().id(2L).build();
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList()))
                .thenReturn(List.of(selfiePhoto(1L, user), selfiePhoto(2L, user), selfiePhoto(3L, otherUser)));

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.COLLAGE_SELFIE_PHOTO_ACCESS_DENIED);
    }

    @Test
    void create_throwsWhenFrameNotFound() {
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList()))
                .thenReturn(List.of(selfiePhoto(1L, user), selfiePhoto(2L, user), selfiePhoto(3L, user)));
        when(frameRepository.findById(99L)).thenReturn(Optional.empty());

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), 99L);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.FRAME_NOT_FOUND);

        verify(fileStorageService, never()).storeCollagePhoto(any());
    }

    @Test
    void create_success_composesOrderedImageAndPersistsCollage() throws IOException {
        SelfiePhoto photo1 = selfiePhoto(1L, user);
        SelfiePhoto photo2 = selfiePhoto(2L, user);
        SelfiePhoto photo3 = selfiePhoto(3L, user);
        // repository returns photos out of the request order to verify request-order slotting
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList())).thenReturn(List.of(photo3, photo1, photo2));
        when(fileStorageService.loadSelfiePhoto(any())).thenReturn(fakeImageResource());
        when(fileStorageService.storeCollagePhoto(any())).thenReturn("stored-key.png");

        Collage savedCollage = Collage.builder()
                .id(100L)
                .resultImageUrl("stored-key.png")
                .createdAt(LocalDateTime.now())
                .build();
        when(collagePersistenceService.save(eq(user), eq(null), eq("stored-key.png"), anyList()))
                .thenReturn(savedCollage);
        when(fileStorageService.createCollagePhotoUrl("stored-key.png", 100L))
                .thenReturn("https://signed.example.com/collage-100");

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), null);

        CollageResponseDTO.CollageCreateResponse response = collageCommandService.create(user, request);

        assertThat(response.collageId()).isEqualTo(100L);
        assertThat(response.imageUrl()).isEqualTo("https://signed.example.com/collage-100");

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<SelfiePhoto>> photosCaptor = ArgumentCaptor.forClass(List.class);
        verify(collagePersistenceService).save(eq(user), eq(null), eq("stored-key.png"), photosCaptor.capture());
        assertThat(photosCaptor.getValue()).containsExactly(photo1, photo2, photo3);

        ArgumentCaptor<byte[]> imageCaptor = ArgumentCaptor.forClass(byte[].class);
        verify(fileStorageService).storeCollagePhoto(imageCaptor.capture());
        BufferedImage composed = ImageIO.read(new ByteArrayInputStream(imageCaptor.getValue()));
        assertThat(composed.getWidth()).isEqualTo(600);
        assertThat(composed.getHeight()).isEqualTo(800 * 3 + 8 * 2);
    }

    @Test
    void create_success_withFrame_passesResolvedFrameToPersistence() throws IOException {
        Frame frame = Frame.builder().id(5L).frameImageUrl("frame-key.png").build();
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList()))
                .thenReturn(List.of(selfiePhoto(1L, user), selfiePhoto(2L, user), selfiePhoto(3L, user)));
        when(frameRepository.findById(5L)).thenReturn(Optional.of(frame));
        when(fileStorageService.loadSelfiePhoto(any())).thenReturn(fakeImageResource());
        when(fileStorageService.storeCollagePhoto(any())).thenReturn("stored-key.png");
        when(collagePersistenceService.save(eq(user), eq(frame), eq("stored-key.png"), anyList()))
                .thenReturn(Collage.builder().id(200L).resultImageUrl("stored-key.png").createdAt(LocalDateTime.now()).build());

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), 5L);

        collageCommandService.create(user, request);

        verify(collagePersistenceService).save(eq(user), eq(frame), eq("stored-key.png"), anyList());
    }

    @Test
    void create_deletesUploadedFileWhenPersistenceFails() throws IOException {
        when(selfiePhotoRepository.findAllByIdInWithUser(anyList()))
                .thenReturn(List.of(selfiePhoto(1L, user), selfiePhoto(2L, user), selfiePhoto(3L, user)));
        when(fileStorageService.loadSelfiePhoto(any())).thenReturn(fakeImageResource());
        when(fileStorageService.storeCollagePhoto(any())).thenReturn("stored-key.png");
        when(collagePersistenceService.save(eq(user), eq(null), eq("stored-key.png"), anyList()))
                .thenThrow(new RuntimeException("db failure"));

        CollageRequestDTO.CollageCreateRequest request =
                new CollageRequestDTO.CollageCreateRequest(List.of(1L, 2L, 3L), null);

        assertThatThrownBy(() -> collageCommandService.create(user, request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("db failure");

        verify(fileStorageService).deleteCollagePhoto("stored-key.png");
    }

    @Test
    void createFrame_success_savesAndReturnsFrame() {
        CollageRequestDTO.FrameCreateRequest request =
                new CollageRequestDTO.FrameCreateRequest("클래식", "https://cdn.timetrip.app/frames/classic.png");
        when(frameRepository.save(any(Frame.class))).thenAnswer(invocation -> {
            Frame toSave = invocation.getArgument(0);
            return Frame.builder().id(1L).name(toSave.getName()).frameImageUrl(toSave.getFrameImageUrl()).build();
        });

        CollageResponseDTO.FrameResponse response = collageCommandService.createFrame(ADMIN_KEY, request);

        assertThat(response.frameId()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("클래식");
        assertThat(response.frameImageUrl()).isEqualTo("https://cdn.timetrip.app/frames/classic.png");
    }

    @Test
    void createFrame_throwsWhenAdminKeyIsMissing() {
        CollageRequestDTO.FrameCreateRequest request =
                new CollageRequestDTO.FrameCreateRequest("클래식", "https://cdn.timetrip.app/frames/classic.png");

        assertThatThrownBy(() -> collageCommandService.createFrame(null, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.FRAME_ADMIN_ACCESS_DENIED);

        verify(frameRepository, never()).save(any());
    }

    @Test
    void createFrame_throwsWhenAdminKeyIsWrong() {
        CollageRequestDTO.FrameCreateRequest request =
                new CollageRequestDTO.FrameCreateRequest("클래식", "https://cdn.timetrip.app/frames/classic.png");

        assertThatThrownBy(() -> collageCommandService.createFrame("wrong-key", request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.FRAME_ADMIN_ACCESS_DENIED);
    }

    @Test
    void createFrame_throwsWhenAdminKeyNotConfigured() {
        CollageCommandServiceImpl serviceWithoutAdminKey = new CollageCommandServiceImpl(
                selfiePhotoRepository, frameRepository, fileStorageService, collagePersistenceService, "");
        CollageRequestDTO.FrameCreateRequest request =
                new CollageRequestDTO.FrameCreateRequest("클래식", "https://cdn.timetrip.app/frames/classic.png");

        assertThatThrownBy(() -> serviceWithoutAdminKey.createFrame(ADMIN_KEY, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.FRAME_ADMIN_ACCESS_DENIED);
    }

    @Test
    void createFrame_throwsWhenFrameImageUrlIsBlank() {
        CollageRequestDTO.FrameCreateRequest request = new CollageRequestDTO.FrameCreateRequest("클래식", "  ");

        assertThatThrownBy(() -> collageCommandService.createFrame(ADMIN_KEY, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.INVALID_FRAME_IMAGE_URL);
    }

    @Test
    void createFrame_throwsWhenFrameImageUrlIsNull() {
        CollageRequestDTO.FrameCreateRequest request = new CollageRequestDTO.FrameCreateRequest("클래식", null);

        assertThatThrownBy(() -> collageCommandService.createFrame(ADMIN_KEY, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.INVALID_FRAME_IMAGE_URL);
    }

    @Test
    void createFrame_throwsWhenFrameImageUrlHasUnsupportedScheme() {
        CollageRequestDTO.FrameCreateRequest request =
                new CollageRequestDTO.FrameCreateRequest("클래식", "ftp://cdn.timetrip.app/frames/classic.png");

        assertThatThrownBy(() -> collageCommandService.createFrame(ADMIN_KEY, request))
                .isInstanceOf(CollageException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollageErrorCode.INVALID_FRAME_IMAGE_URL);
    }

    private SelfiePhoto selfiePhoto(Long id, User owner) {
        return SelfiePhoto.builder()
                .id(id)
                .user(owner)
                .photoUrl(id + ".jpg")
                .takenAt(LocalDateTime.now())
                .build();
    }

    private Resource fakeImageResource() throws IOException {
        BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return new ByteArrayResource(out.toByteArray());
    }
}

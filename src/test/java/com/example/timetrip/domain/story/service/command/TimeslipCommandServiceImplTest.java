package com.example.timetrip.domain.story.service.command;

import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.dto.TimeslipRequestDTO;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.exception.TimeslipErrorCode;
import com.example.timetrip.domain.story.exception.TimeslipException;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.story.repository.TimeslipPhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TimeslipCommandServiceImplTest {

    @Mock
    private StoryRepository storyRepository;
    @Mock
    private AudioFileRepository audioFileRepository;
    @Mock
    private TimeslipPhotoRepository timeslipPhotoRepository;
    @Mock
    private FileStorageService fileStorageService;

    @InjectMocks
    private TimeslipCommandServiceImpl timeslipCommandService;

    private final User user = User.builder().id(1L).language("ko").build();
    private final Spot spot = Spot.builder().id(10L).build();

    @Test
    void save_throwsWhenPhotoMissing() {
        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 10L, null);

        assertThatThrownBy(() -> timeslipCommandService.save(user, request))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.INVALID_TIMESLIP_PHOTO);

        verify(storyRepository, never()).findById(any());
    }

    @Test
    void save_throwsWhenContentTypeUnsupported() {
        MultipartFile photo = new MockMultipartFile("photo", "a.gif", "image/gif", new byte[]{1});
        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 10L, photo);

        assertThatThrownBy(() -> timeslipCommandService.save(user, request))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.INVALID_TIMESLIP_PHOTO);
    }

    @Test
    void save_throwsWhenStoryNotFound() {
        MultipartFile photo = new MockMultipartFile("photo", "a.png", "image/png", new byte[]{1});
        when(storyRepository.findById(100L)).thenReturn(Optional.empty());
        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 10L, photo);

        assertThatThrownBy(() -> timeslipCommandService.save(user, request))
                .isInstanceOf(StoryException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", StoryErrorCode.STORY_NOT_FOUND);

        verify(fileStorageService, never()).storeTimeslipPhoto(any());
    }

    @Test
    void save_throwsWhenSpotIdDoesNotMatchStory() {
        MultipartFile photo = new MockMultipartFile("photo", "a.png", "image/png", new byte[]{1});
        Story story = Story.builder().id(100L).spot(spot).storyType(Story.StoryType.NORMAL).build();
        when(storyRepository.findById(100L)).thenReturn(Optional.of(story));
        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 999L, photo);

        assertThatThrownBy(() -> timeslipCommandService.save(user, request))
                .isInstanceOf(StoryException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", StoryErrorCode.STORY_NOT_FOUND);

        verify(fileStorageService, never()).storeTimeslipPhoto(any());
    }

    @Test
    void save_success_storesFileAndReturnsResponse() {
        MultipartFile photo = new MockMultipartFile("photo", "a.png", "image/png", new byte[]{1});
        Story story = Story.builder().id(100L).spot(spot).storyType(Story.StoryType.NORMAL)
                .titleKo("스토리").overlayImageUrl("overlay.png").build();
        when(storyRepository.findById(100L)).thenReturn(Optional.of(story));
        when(fileStorageService.storeTimeslipPhoto(photo)).thenReturn("stored-key.png");
        when(timeslipPhotoRepository.save(any())).thenAnswer(invocation -> {
            TimeslipPhoto toSave = invocation.getArgument(0);
            return TimeslipPhoto.builder()
                    .id(500L)
                    .user(toSave.getUser())
                    .story(toSave.getStory())
                    .overlayImageUrl(toSave.getOverlayImageUrl())
                    .resultPhotoUrl(toSave.getResultPhotoUrl())
                    .takenAt(toSave.getTakenAt())
                    .build();
        });
        when(fileStorageService.createTimeslipPhotoUrl("stored-key.png", 500L))
                .thenReturn("https://signed.example.com/timeslip-500");

        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 10L, photo);

        TimeslipResponseDTO.TimeslipPhotoSaveResponse response = timeslipCommandService.save(user, request);

        assertThat(response.timeslipPhotoId()).isEqualTo(500L);
        assertThat(response.resultPhotoUrl()).isEqualTo("https://signed.example.com/timeslip-500");
        assertThat(response.overlayImageUrl()).isEqualTo("overlay.png");
    }

    @Test
    void save_deletesStoredFileWhenPersistenceFails() {
        MultipartFile photo = new MockMultipartFile("photo", "a.png", "image/png", new byte[]{1});
        Story story = Story.builder().id(100L).spot(spot).storyType(Story.StoryType.NORMAL).build();
        when(storyRepository.findById(100L)).thenReturn(Optional.of(story));
        when(fileStorageService.storeTimeslipPhoto(photo)).thenReturn("stored-key.png");
        when(timeslipPhotoRepository.save(any())).thenThrow(new DataIntegrityViolationException("boom"));

        TimeslipRequestDTO.TimeslipPhotoSaveRequest request =
                new TimeslipRequestDTO.TimeslipPhotoSaveRequest(100L, 10L, photo);

        assertThatThrownBy(() -> timeslipCommandService.save(user, request))
                .isInstanceOf(DataIntegrityViolationException.class);

        verify(fileStorageService).deleteTimeslipPhoto("stored-key.png");
    }
}

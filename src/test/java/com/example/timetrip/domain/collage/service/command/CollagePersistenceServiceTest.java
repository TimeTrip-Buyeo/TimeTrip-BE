package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.CollagePhoto;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.repository.CollagePhotoRepository;
import com.example.timetrip.domain.collage.repository.CollageRepository;
import com.example.timetrip.domain.user.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CollagePersistenceServiceTest {

    @Mock
    private CollageRepository collageRepository;
    @Mock
    private CollagePhotoRepository collagePhotoRepository;

    @InjectMocks
    private CollagePersistenceService collagePersistenceService;

    private final User user = User.builder().id(1L).build();

    @Test
    void save_persistsPhotosInGivenOrderWithSequentialSlotNumbers() {
        Collage savedCollage = Collage.builder()
                .id(100L)
                .user(user)
                .resultImageUrl("k.png")
                .createdAt(LocalDateTime.now())
                .build();
        when(collageRepository.saveAndFlush(any(Collage.class))).thenReturn(savedCollage);

        SelfiePhoto photo1 = SelfiePhoto.builder().id(1L).build();
        SelfiePhoto photo2 = SelfiePhoto.builder().id(2L).build();
        SelfiePhoto photo3 = SelfiePhoto.builder().id(3L).build();

        Collage result = collagePersistenceService.save(user, null, "k.png", List.of(photo1, photo2, photo3));

        assertThat(result).isSameAs(savedCollage);

        ArgumentCaptor<CollagePhoto> captor = ArgumentCaptor.forClass(CollagePhoto.class);
        verify(collagePhotoRepository, times(3)).save(captor.capture());
        List<CollagePhoto> saved = captor.getAllValues();

        assertThat(saved.get(0).getSlotNumber()).isEqualTo((byte) 1);
        assertThat(saved.get(0).getSelfiePhoto()).isSameAs(photo1);
        assertThat(saved.get(1).getSlotNumber()).isEqualTo((byte) 2);
        assertThat(saved.get(1).getSelfiePhoto()).isSameAs(photo2);
        assertThat(saved.get(2).getSlotNumber()).isEqualTo((byte) 3);
        assertThat(saved.get(2).getSelfiePhoto()).isSameAs(photo3);
        assertThat(saved).allMatch(collagePhoto -> collagePhoto.getCollage() == savedCollage);
    }

    @Test
    void save_setsFrameAndDenormalizedFrameImageUrlWhenFrameProvided() {
        Frame frame = Frame.builder().id(9L).frameImageUrl("frame-key.png").build();
        ArgumentCaptor<Collage> collageCaptor = ArgumentCaptor.forClass(Collage.class);
        when(collageRepository.saveAndFlush(collageCaptor.capture())).thenAnswer(invocation -> invocation.getArgument(0));

        collagePersistenceService.save(user, frame, "result.png", List.of(
                SelfiePhoto.builder().id(1L).build(),
                SelfiePhoto.builder().id(2L).build(),
                SelfiePhoto.builder().id(3L).build()
        ));

        Collage captured = collageCaptor.getValue();
        assertThat(captured.getFrame()).isSameAs(frame);
        assertThat(captured.getFrameImageUrl()).isEqualTo("frame-key.png");
        assertThat(captured.getResultImageUrl()).isEqualTo("result.png");
    }

    @Test
    void save_leavesFrameImageUrlNullWhenNoFrameProvided() {
        ArgumentCaptor<Collage> collageCaptor = ArgumentCaptor.forClass(Collage.class);
        when(collageRepository.saveAndFlush(collageCaptor.capture())).thenAnswer(invocation -> invocation.getArgument(0));

        collagePersistenceService.save(user, null, "result.png", List.of(
                SelfiePhoto.builder().id(1L).build(),
                SelfiePhoto.builder().id(2L).build(),
                SelfiePhoto.builder().id(3L).build()
        ));

        Collage captured = collageCaptor.getValue();
        assertThat(captured.getFrame()).isNull();
        assertThat(captured.getFrameImageUrl()).isNull();
    }
}

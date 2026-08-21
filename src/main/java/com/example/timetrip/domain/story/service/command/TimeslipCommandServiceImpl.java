package com.example.timetrip.domain.story.service.command;

import com.example.timetrip.domain.story.converter.TimeslipConverter;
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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TimeslipCommandServiceImpl implements TimeslipCommandService {

    private final StoryRepository storyRepository;
    private final AudioFileRepository audioFileRepository;
    private final TimeslipPhotoRepository timeslipPhotoRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional
    public TimeslipResponseDTO.TimeslipPhotoSaveResponse save(User user, TimeslipRequestDTO.TimeslipPhotoSaveRequest request) {
        validatePhotoFile(request.photo());

        Story story = storyRepository.findById(request.storyId())
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));

        if (!supportsSpot(story, request.spotId())) {
            throw new StoryException(StoryErrorCode.STORY_NOT_FOUND);
        }

        String resultPhotoUrl = fileStorageService.storeTimeslipPhoto(request.photo());
        try {
            TimeslipPhoto timeslipPhoto = timeslipPhotoRepository.save(TimeslipPhoto.builder()
                    .user(user)
                    .story(story)
                    .overlayImageUrl(story.getOverlayImageUrl())
                    .resultPhotoUrl(resultPhotoUrl)
                    .takenAt(LocalDateTime.now())
                    .build());

            return TimeslipConverter.toTimeslipPhotoSaveResponse(
                    timeslipPhoto,
                    story,
                    user.getLanguage(),
                    fileStorageService.createTimeslipPhotoUrl(timeslipPhoto.getResultPhotoUrl(), timeslipPhoto.getId())
            );
        } catch (RuntimeException e) {
            fileStorageService.deleteTimeslipPhoto(resultPhotoUrl);
            throw e;
        }
    }

    private boolean supportsSpot(Story story, Long spotId) {
        if (story.getSpot().getId().equals(spotId)) {
            return true;
        }
        return !Optional.ofNullable(audioFileRepository.findAllByStoryIdAndOptionalSpotIdOrderByLanguageAsc(story.getId(), spotId))
                .orElseGet(java.util.List::of)
                .isEmpty();
    }

    private void validatePhotoFile(MultipartFile photo) {
        if (photo == null || photo.isEmpty()) {
            throw new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO);
        }

        String contentType = photo.getContentType();
        if (!"image/jpeg".equals(contentType) && !"image/png".equals(contentType)) {
            throw new TimeslipException(TimeslipErrorCode.INVALID_TIMESLIP_PHOTO);
        }
    }
}

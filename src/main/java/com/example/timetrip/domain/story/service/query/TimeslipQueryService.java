package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import org.springframework.core.io.Resource;

public interface TimeslipQueryService {

    TimeslipResponseDTO.TimeslipOverlayResponse getTimeslipOverlay(User user, Long spotId, Integer month, String language);

    TimeslipResponseDTO.SpotStoryResponse getSpotStory(Long spotId, Integer month, String language);

    TimeslipResponseDTO.AudioGuideResponse getAudioGuide(Long storyId, String language);

    TimeslipResponseDTO.AudioGuideResponse getNormalAudioGuideBySpotId(Long spotId, String language);

    Resource getFile(User user, Long timeslipPhotoId);
}

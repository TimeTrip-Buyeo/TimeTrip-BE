package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.story.service.query.OdiiAudioGuideQueryService;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.spotAdmin.service.query.AddressQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SpotAdminCommandServiceImpl implements SpotAdminCommandService {

    private final SpotRepository spotRepository;
    private final AddressQueryService addressQueryService;
    private final StoryRepository storyRepository;
    private final AudioFileRepository audioFileRepository;
    private final OdiiAudioGuideQueryService odiiAudioGuideQueryService;

    @Override
    @Transactional
    public SpotResponseDTO.SpotDetailResponse create(SpotAdminRequestDTO.SpotCreateRequest request) {
        List<SpotAdminResponseDTO.AddressSearchResponse> results = addressQueryService.search(request.query());
        if (results.isEmpty()) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: " + request.query());
        }
        SpotAdminResponseDTO.AddressSearchResponse resolved = results.get(0);

        Spot spot = Spot.builder()
                .nameKo(resolved.placeName())
                .nameEn(request.nameEn())
                .nameJp(request.nameJp())
                .nameZh(request.nameZh())
                .location(Spot.toPoint(resolved.latitude(), resolved.longitude()))
                .address(resolved.address())
                .thumbnailUrl(request.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotDetailResponse(spotRepository.save(spot));
    }

    @Override
    @Transactional
    public SpotResponseDTO.SpotDetailResponse registerByContentId(SpotAdminRequestDTO.SpotRegisterRequest request) {
        SpotAdminResponseDTO.TourDetailResponse detail = addressQueryService.getDetail(request.contentId());
        if (detail == null) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: contentId=" + request.contentId());
        }

        Spot spot = Spot.builder()
                .nameKo(request.nameKo())
                .nameEn(request.nameEn())
                .nameJp(request.nameJp())
                .nameZh(request.nameZh())
                .location(Spot.toPoint(detail.latitude(), detail.longitude()))
                .address(detail.address())
                .thumbnailUrl(detail.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotDetailResponse(spotRepository.save(spot));
    }

    @Override
    @Transactional
    public SpotAdminResponseDTO.NormalStorySyncResponse syncNormalStories(SpotAdminRequestDTO.NormalStorySyncRequest request) {
        SpotAdminRequestDTO.NormalStorySyncRequest resolvedRequest = request == null
                ? new SpotAdminRequestDTO.NormalStorySyncRequest(null, null, null)
                : request;

        List<SpotAdminResponseDTO.NormalStorySyncItem> results = new ArrayList<>();
        List<Spot> spots = spotRepository.findAllByOrderByIdAsc();

        for (Spot spot : spots) {
            results.add(syncNormalStory(spot, resolvedRequest));
        }

        return new SpotAdminResponseDTO.NormalStorySyncResponse(
                spots.size(),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.CREATED),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.UPDATED),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.SKIPPED_EXISTS),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.NOT_FOUND),
                results
        );
    }

    private SpotAdminResponseDTO.NormalStorySyncItem syncNormalStory(
            Spot spot,
            SpotAdminRequestDTO.NormalStorySyncRequest request
    ) {
        Optional<Story> normalStory = storyRepository.findFirstBySpotIdAndStoryTypeOrderByIdAsc(
                spot.getId(),
                Story.StoryType.NORMAL
        );

        if (normalStory.isPresent() && hasText(normalStory.get().getContentKo()) && !request.shouldOverwrite()) {
            Story story = normalStory.get();
            return new SpotAdminResponseDTO.NormalStorySyncItem(
                    spot.getId(),
                    spot.getNameKo(),
                    story.getId(),
                    null,
                    story.getTitleKo(),
                    findKoreanAudioUrl(story.getId()).orElse(null),
                    SpotAdminResponseDTO.SyncStatus.SKIPPED_EXISTS,
                    "이미 NORMAL 스토리 스크립트가 있어 건너뜁니다."
            );
        }

        List<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidates =
                odiiAudioGuideQueryService.findNearbyKoreanStories(
                        spot.getLatitude(),
                        spot.getLongitude(),
                        request.resolvedRadiusMeters(),
                        request.resolvedNumOfRows()
                );

        Optional<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidate = candidates.stream()
                .filter(this::hasGuideContent)
                .findFirst();

        if (candidate.isEmpty()) {
            return new SpotAdminResponseDTO.NormalStorySyncItem(
                    spot.getId(),
                    spot.getNameKo(),
                    normalStory.map(Story::getId).orElse(null),
                    null,
                    null,
                    null,
                    SpotAdminResponseDTO.SyncStatus.NOT_FOUND,
                    "관광공사 Odii에서 사용할 수 있는 근처 오디오가이드를 찾지 못했습니다."
            );
        }

        OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide = candidate.get();
        Story story = normalStory
                .map(existing -> updateExistingNormalStory(existing, guide, spot))
                .orElseGet(() -> createNormalStory(spot, guide));
        upsertKoreanAudioFile(story, guide, request.shouldOverwrite());

        SpotAdminResponseDTO.SyncStatus status = normalStory.isPresent()
                ? SpotAdminResponseDTO.SyncStatus.UPDATED
                : SpotAdminResponseDTO.SyncStatus.CREATED;

        return new SpotAdminResponseDTO.NormalStorySyncItem(
                spot.getId(),
                spot.getNameKo(),
                story.getId(),
                guide.externalStoryId(),
                story.getTitleKo(),
                guide.audioUrl(),
                status,
                status == SpotAdminResponseDTO.SyncStatus.CREATED
                        ? "NORMAL 스토리를 생성했습니다."
                        : "기존 NORMAL 스토리를 갱신했습니다."
        );
    }

    private Story createNormalStory(Spot spot, OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide) {
        Story story = Story.builder()
                .spot(spot)
                .storyType(Story.StoryType.NORMAL)
                .titleKo(resolveTitle(guide, spot))
                .contentKo(resolveContent(guide))
                .guideText("오디오 가이드를 재생해보세요.")
                .build();
        return storyRepository.save(story);
    }

    private Story updateExistingNormalStory(
            Story story,
            OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide,
            Spot spot
    ) {
        story.updateKoreanNormalGuide(resolveTitle(guide, spot), resolveContent(guide));
        return story;
    }

    private void upsertKoreanAudioFile(
            Story story,
            OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide,
            boolean overwrite
    ) {
        if (!hasText(guide.audioUrl())) {
            return;
        }

        Optional<AudioFile> audioFile = audioFileRepository.findFirstByStoryIdAndLanguageIgnoreCase(story.getId(), "ko");
        if (audioFile.isPresent()) {
            if (overwrite) {
                audioFile.get().updateFile(guide.audioUrl(), guide.durationSec());
            }
            return;
        }

        audioFileRepository.save(AudioFile.builder()
                .story(story)
                .filePath(guide.audioUrl())
                .language("ko")
                .durationSec(guide.durationSec())
                .build());
    }

    private Optional<String> findKoreanAudioUrl(Long storyId) {
        return audioFileRepository.findFirstByStoryIdAndLanguageIgnoreCase(storyId, "ko")
                .map(AudioFile::getFilePath);
    }

    private boolean hasGuideContent(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide) {
        return hasText(guide.title()) || hasText(guide.script()) || hasText(guide.audioUrl());
    }

    private String resolveTitle(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide, Spot spot) {
        return hasText(guide.title()) ? guide.title() : spot.getNameKo() + " 기본 가이드";
    }

    private String resolveContent(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide) {
        return hasText(guide.script()) ? guide.script() : "오디오 가이드를 재생해보세요.";
    }

    private int countByStatus(
            List<SpotAdminResponseDTO.NormalStorySyncItem> results,
            SpotAdminResponseDTO.SyncStatus status
    ) {
        return (int) results.stream()
                .filter(result -> result.status() == status)
                .count();
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}

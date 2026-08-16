package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.story.service.query.OdiiAudioGuideQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.Optional;

/**
 * 스팟 한 곳에 대한 NORMAL 스토리 동기화를 처리한다.
 * 스팟마다 REQUIRES_NEW로 별도 트랜잭션을 열기 때문에, 특정 스팟에서 예외
 * (Odii 응답 파싱 실패, 타임아웃, 저장 제약 위반 등)가 발생해도 그 트랜잭션만
 * 롤백되고, 이미 처리를 마친 다른 스팟들의 결과는 그대로 유지된다.
 * 호출부(SpotAdminCommandServiceImpl)는 이 메서드를 반드시 예외를 캐치하며 호출해야 한다.
 */
@Service
@RequiredArgsConstructor
public class NormalStorySyncItemProcessor {

    // Story.titleKo 컬럼 길이(200)를 넘는 제목을 그대로 저장하면 DB 제약 위반으로
    // 해당 스팟 처리가 실패하므로, 저장 전에 미리 잘라낸다.
    private static final int TITLE_MAX_LENGTH = 200;

    private final StoryRepository storyRepository;
    private final AudioFileRepository audioFileRepository;
    private final OdiiAudioGuideQueryService odiiAudioGuideQueryService;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public SpotAdminResponseDTO.NormalStorySyncItem syncOne(
            Spot spot,
            Long existingStoryId,
            boolean hasExistingContent,
            String existingKoreanAudioUrl,
            SpotAdminRequestDTO.NormalStorySyncRequest request
    ) {
        Optional<Story> normalStory = existingStoryId == null
                ? Optional.empty()
                : storyRepository.findById(existingStoryId);

        if (normalStory.isPresent() && hasExistingContent && !request.shouldOverwrite()) {
            Story story = normalStory.get();
            return new SpotAdminResponseDTO.NormalStorySyncItem(
                    spot.getId(),
                    spot.getNameKo(),
                    story.getId(),
                    null,
                    story.getTitleKo(),
                    existingKoreanAudioUrl,
                    SpotAdminResponseDTO.SyncStatus.SKIPPED_EXISTS,
                    "이미 NORMAL 스토리 스크립트가 있어 건너뜁니다."
            );
        }

        var candidates = odiiAudioGuideQueryService.findNearbyKoreanStories(
                spot.getLatitude(),
                spot.getLongitude(),
                request.resolvedRadiusMeters(),
                request.resolvedNumOfRows()
        );

        Optional<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidate = candidates.stream()
                .filter(this::hasGuideContent)
                .min(Comparator.comparing(
                        OdiiAudioGuideQueryService.OdiiAudioGuideCandidate::distanceMeters,
                        Comparator.nullsLast(Double::compareTo)
                ));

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

    private boolean hasGuideContent(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide) {
        return hasText(guide.title()) || hasText(guide.script()) || hasText(guide.audioUrl());
    }

    private String resolveTitle(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide, Spot spot) {
        String title = hasText(guide.title()) ? guide.title() : spot.getNameKo() + " 기본 가이드";
        return title.length() > TITLE_MAX_LENGTH ? title.substring(0, TITLE_MAX_LENGTH) : title;
    }

    private String resolveContent(OdiiAudioGuideQueryService.OdiiAudioGuideCandidate guide) {
        return hasText(guide.script()) ? guide.script() : "오디오 가이드를 재생해보세요.";
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}

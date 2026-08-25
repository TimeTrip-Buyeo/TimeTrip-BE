package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.repository.CollagePhotoRepository;
import com.example.timetrip.domain.collage.repository.CollageRepository;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import com.example.timetrip.domain.story.repository.TimeslipPhotoRepository;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.function.Consumer;

// 회원탈퇴 시 유저가 남긴 개인 콘텐츠(콜라주/셀피/타임슬립 사진, 도감 진행상황)를 정리한다.
// DB에 ON DELETE CASCADE가 없어 자식 -> 부모 순으로 직접 지워야 한다:
// CollagePhoto -> (Collage, SelfiePhoto) -> UserCollection -> TimeslipPhoto
@Slf4j
@Component
@RequiredArgsConstructor
class UserWithdrawalCleanupService {

    private final CollagePhotoRepository collagePhotoRepository;
    private final CollageRepository collageRepository;
    private final SelfiePhotoRepository selfiePhotoRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final TimeslipPhotoRepository timeslipPhotoRepository;
    private final FileStorageService fileStorageService;

    void deleteUserContent(Long userId) {
        List<Collage> collages = collageRepository.findAllByUserIdOrderByCreatedAtDesc(userId);
        List<SelfiePhoto> selfiePhotos = selfiePhotoRepository.findAllByUserId(userId);
        List<TimeslipPhoto> timeslipPhotos = timeslipPhotoRepository.findAllByUserId(userId);

        List<Long> collageIds = collages.stream().map(Collage::getId).toList();
        if (!collageIds.isEmpty()) {
            collagePhotoRepository.deleteAllByCollageIdIn(collageIds);
        }

        collages.forEach(collage -> deleteFileQuietly(collage.getResultImageUrl(), fileStorageService::deleteCollagePhoto));
        selfiePhotos.forEach(selfiePhoto -> deleteFileQuietly(selfiePhoto.getPhotoUrl(), fileStorageService::deleteSelfiePhoto));
        timeslipPhotos.forEach(timeslipPhoto -> deleteFileQuietly(timeslipPhoto.getResultPhotoUrl(), fileStorageService::deleteTimeslipPhoto));

        collageRepository.deleteAllByUserId(userId);
        selfiePhotoRepository.deleteAllByUserId(userId);
        userCollectionRepository.deleteAllByUserId(userId);
        timeslipPhotoRepository.deleteAllByUserId(userId);
    }

    private void deleteFileQuietly(String objectKey, Consumer<String> deleter) {
        if (!StringUtils.hasText(objectKey)) {
            return;
        }
        try {
            deleter.accept(objectKey);
        } catch (Exception e) {
            log.warn("탈퇴 처리 중 파일 삭제 실패 - objectKey: {}", objectKey, e);
        }
    }
}

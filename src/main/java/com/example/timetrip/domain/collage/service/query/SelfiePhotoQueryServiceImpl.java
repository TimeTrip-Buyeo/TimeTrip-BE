package com.example.timetrip.domain.collage.service.query;

import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.exception.SelfieErrorCode;
import com.example.timetrip.domain.collage.exception.SelfieException;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SelfiePhotoQueryServiceImpl implements SelfiePhotoQueryService {

    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional(readOnly = true)
    public Resource getFile(User user, Long selfiePhotoId) {
        SelfiePhoto selfiePhoto = selfiePhotoRepository.findByIdWithUser(selfiePhotoId)
                .orElseThrow(() -> new SelfieException(SelfieErrorCode.SELFIE_PHOTO_NOT_FOUND));

        if (!selfiePhoto.getUser().getId().equals(user.getId())) {
            throw new SelfieException(SelfieErrorCode.SELFIE_PHOTO_NOT_FOUND);
        }

        return fileStorageService.loadSelfiePhoto(selfiePhoto.getPhotoUrl());
    }
}

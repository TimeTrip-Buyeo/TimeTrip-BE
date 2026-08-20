package com.example.timetrip.domain.collage.service.query;

import com.example.timetrip.domain.collage.converter.CollageConverter;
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
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CollageQueryServiceImpl implements CollageQueryService {

    private final SelfiePhotoRepository selfiePhotoRepository;
    private final CollageRepository collageRepository;
    private final CollagePhotoRepository collagePhotoRepository;
    private final FrameRepository frameRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional(readOnly = true)
    public CollageResponseDTO.SelfiePhotoOptionListResponse getSelfiePhotoOptions(
            User user,
            Long collectionItemId,
            Long spotId,
            String language
    ) {
        List<SelfiePhoto> selfiePhotos;
        if (collectionItemId != null) {
            selfiePhotos = selfiePhotoRepository.findAllByUserIdAndCollectionItemIdWithAlbumData(
                    user.getId(),
                    collectionItemId
            );
        } else if (spotId != null) {
            selfiePhotos = selfiePhotoRepository.findAllByUserIdAndSpotIdWithAlbumData(user.getId(), spotId);
        } else {
            selfiePhotos = selfiePhotoRepository.findAllByUserIdWithAlbumData(user.getId());
        }

        return CollageConverter.toSelfiePhotoOptionListResponse(selfiePhotos, language, this::createSelfiePhotoUrl);
    }

    @Override
    @Transactional(readOnly = true)
    public CollageResponseDTO.CollageListResponse getCollages(User user) {
        List<Collage> collages = collageRepository.findAllByUserIdOrderByCreatedAtDesc(user.getId());
        return CollageConverter.toCollageListResponse(collages, this::createCollagePhotoUrl);
    }

    @Override
    @Transactional(readOnly = true)
    public CollageResponseDTO.CollageDetailResponse getCollageDetail(User user, Long collageId) {
        Collage collage = findOwnedCollage(user, collageId);
        List<CollagePhoto> collagePhotos = collagePhotoRepository.findAllByCollageIdOrderBySlotNumberAsc(collageId);
        return CollageConverter.toCollageDetailResponse(
                collage,
                collagePhotos,
                createCollagePhotoUrl(collage),
                this::createSelfiePhotoUrl
        );
    }

    @Override
    @Transactional(readOnly = true)
    public CollageResponseDTO.FrameListResponse getFrames() {
        List<Frame> frames = frameRepository.findAllByOrderByIdAsc();
        return CollageConverter.toFrameListResponse(frames);
    }

    @Override
    @Transactional(readOnly = true)
    public Resource getFile(User user, Long collageId) {
        Collage collage = findOwnedCollage(user, collageId);
        return fileStorageService.loadCollagePhoto(collage.getResultImageUrl());
    }

    private Collage findOwnedCollage(User user, Long collageId) {
        Collage collage = collageRepository.findByIdWithUser(collageId)
                .orElseThrow(() -> new CollageException(CollageErrorCode.COLLAGE_NOT_FOUND));

        if (!collage.getUser().getId().equals(user.getId())) {
            throw new CollageException(CollageErrorCode.COLLAGE_ACCESS_DENIED);
        }

        return collage;
    }

    private String createSelfiePhotoUrl(SelfiePhoto selfiePhoto) {
        return fileStorageService.createSelfiePhotoUrl(selfiePhoto.getPhotoUrl(), selfiePhoto.getId());
    }

    private String createCollagePhotoUrl(Collage collage) {
        return fileStorageService.createCollagePhotoUrl(collage.getResultImageUrl(), collage.getId());
    }
}

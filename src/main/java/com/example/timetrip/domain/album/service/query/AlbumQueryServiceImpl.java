package com.example.timetrip.domain.album.service.query;

import com.example.timetrip.domain.album.converter.AlbumConverter;
import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.album.exception.AlbumErrorCode;
import com.example.timetrip.domain.album.exception.AlbumException;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlbumQueryServiceImpl implements AlbumQueryService {

    private final CollectionItemRepository collectionItemRepository;
    private final SelfiePhotoRepository selfiePhotoRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional(readOnly = true)
    public AlbumResponseDTO.AlbumListResponse getAlbums(User user, String language) {
        List<CollectionItem> collectionItems = collectionItemRepository.findAllByOrderByIdAsc();
        List<SelfiePhoto> selfiePhotos = selfiePhotoRepository.findAllByUserIdWithAlbumData(user.getId());

        return AlbumConverter.toAlbumListResponse(collectionItems, selfiePhotos, language, this::createSelfiePhotoUrl);
    }

    @Override
    @Transactional(readOnly = true)
    public AlbumResponseDTO.AlbumPhotoListResponse getPhotos(
            User user,
            Long collectionItemId,
            String language
    ) {
        CollectionItem collectionItem = collectionItemRepository.findById(collectionItemId)
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));

        List<SelfiePhoto> selfiePhotos = selfiePhotoRepository.findAllByUserIdAndCollectionItemIdWithAlbumData(
                user.getId(),
                collectionItemId
        );

        return AlbumConverter.toAlbumPhotoListResponse(collectionItem, selfiePhotos, language, this::createSelfiePhotoUrl);
    }

    @Override
    @Transactional(readOnly = true)
    public AlbumResponseDTO.AlbumPhotoDetailResponse getPhotoDetail(
            User user,
            Long selfiePhotoId,
            String language
    ) {
        SelfiePhoto selfiePhoto = selfiePhotoRepository.findByIdWithAlbumData(selfiePhotoId)
                .orElseThrow(() -> new AlbumException(AlbumErrorCode.PHOTO_NOT_FOUND));

        if (!selfiePhoto.getUser().getId().equals(user.getId())) {
            throw new AlbumException(AlbumErrorCode.PHOTO_ACCESS_DENIED);
        }

        return AlbumConverter.toAlbumPhotoDetailResponse(selfiePhoto, language, createSelfiePhotoUrl(selfiePhoto));
    }

    private String createSelfiePhotoUrl(SelfiePhoto selfiePhoto) {
        return fileStorageService.createSelfiePhotoUrl(selfiePhoto.getPhotoUrl(), selfiePhoto.getId());
    }
}

package com.example.timetrip.domain.album.service.query;

import com.example.timetrip.domain.album.converter.AlbumConverter;
import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.repository.SelfiePhotoRepository;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlbumQueryServiceImpl implements AlbumQueryService {

    private final CollectionItemRepository collectionItemRepository;
    private final SelfiePhotoRepository selfiePhotoRepository;

    @Override
    @Transactional(readOnly = true)
    public AlbumResponseDTO.AlbumListResponse getAlbums(User user, String language) {
        List<CollectionItem> collectionItems = collectionItemRepository.findAllByOrderByIdAsc();
        List<SelfiePhoto> selfiePhotos = selfiePhotoRepository.findAllByUserIdWithAlbumData(user.getId());

        return AlbumConverter.toAlbumListResponse(collectionItems, selfiePhotos, language);
    }
}

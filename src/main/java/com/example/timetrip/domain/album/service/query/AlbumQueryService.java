package com.example.timetrip.domain.album.service.query;

import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public interface AlbumQueryService {

    AlbumResponseDTO.AlbumListResponse getAlbums(User user, String language);

    AlbumResponseDTO.AlbumPhotoListResponse getPhotos(User user, Long collectionItemId, String language);
}

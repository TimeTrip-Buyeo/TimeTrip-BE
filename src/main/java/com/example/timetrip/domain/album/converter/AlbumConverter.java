package com.example.timetrip.domain.album.converter;

import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.spot.entity.Spot;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AlbumConverter {

    public static AlbumResponseDTO.AlbumListResponse toAlbumListResponse(
            List<CollectionItem> collectionItems,
            List<SelfiePhoto> selfiePhotos,
            String language,
            Function<SelfiePhoto, String> photoUrlResolver
    ) {
        Map<Long, List<SelfiePhoto>> selfiePhotosByCollectionItemId = selfiePhotos.stream()
                .collect(Collectors.groupingBy(selfiePhoto -> selfiePhoto.getUserCollection()
                        .getCollectionItem()
                        .getId()));

        List<AlbumResponseDTO.AlbumResponse> albums = collectionItems.stream()
                .map(collectionItem -> toAlbumResponse(
                        collectionItem,
                        selfiePhotosByCollectionItemId.getOrDefault(collectionItem.getId(), Collections.emptyList()),
                        language,
                        photoUrlResolver
                ))
                .toList();

        return new AlbumResponseDTO.AlbumListResponse(albums);
    }

    public static AlbumResponseDTO.AlbumResponse toAlbumResponse(
            CollectionItem collectionItem,
            List<SelfiePhoto> selfiePhotos,
            String language,
            Function<SelfiePhoto, String> photoUrlResolver
    ) {
        SelfiePhoto latestSelfiePhoto = selfiePhotos.isEmpty() ? null : selfiePhotos.get(0);

        return new AlbumResponseDTO.AlbumResponse(
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                resolveSpotName(collectionItem.getSpot(), language),
                latestSelfiePhoto == null ? null : photoUrlResolver.apply(latestSelfiePhoto),
                (long) selfiePhotos.size(),
                selfiePhotos.isEmpty()
        );
    }

    public static AlbumResponseDTO.AlbumPhotoListResponse toAlbumPhotoListResponse(
            CollectionItem collectionItem,
            List<SelfiePhoto> selfiePhotos,
            String language,
            Function<SelfiePhoto, String> photoUrlResolver
    ) {
        List<AlbumResponseDTO.AlbumPhotoResponse> photos = selfiePhotos.stream()
                .map(selfiePhoto -> toAlbumPhotoResponse(selfiePhoto, photoUrlResolver.apply(selfiePhoto)))
                .toList();

        return new AlbumResponseDTO.AlbumPhotoListResponse(
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                photos
        );
    }

    public static AlbumResponseDTO.AlbumPhotoResponse toAlbumPhotoResponse(SelfiePhoto selfiePhoto, String photoUrl) {
        return new AlbumResponseDTO.AlbumPhotoResponse(
                selfiePhoto.getId(),
                photoUrl,
                selfiePhoto.getTakenAt()
        );
    }

    public static AlbumResponseDTO.AlbumPhotoDetailResponse toAlbumPhotoDetailResponse(
            SelfiePhoto selfiePhoto,
            String language,
            String photoUrl
    ) {
        CollectionItem collectionItem = selfiePhoto.getUserCollection().getCollectionItem();

        return new AlbumResponseDTO.AlbumPhotoDetailResponse(
                selfiePhoto.getId(),
                selfiePhoto.getUser().getId(),
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                resolveSpotName(collectionItem.getSpot(), language),
                photoUrl,
                selfiePhoto.getTakenAt(),
                true
        );
    }

    private static String resolveSpotName(Spot spot, String language) {
        return switch (language) {
            case "en" -> fallback(spot.getNameEn(), spot.getNameKo());
            case "ja" -> fallback(spot.getNameJp(), spot.getNameKo());
            case "zh" -> fallback(spot.getNameZh(), spot.getNameKo());
            default -> spot.getNameKo();
        };
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}

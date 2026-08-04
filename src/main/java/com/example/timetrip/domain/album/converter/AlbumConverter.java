package com.example.timetrip.domain.album.converter;

import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.spot.entity.Spot;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AlbumConverter {

    public static AlbumResponseDTO.AlbumListResponse toAlbumListResponse(
            List<CollectionItem> collectionItems,
            List<SelfiePhoto> selfiePhotos,
            String language
    ) {
        Map<Long, List<SelfiePhoto>> selfiePhotosByCollectionItemId = selfiePhotos.stream()
                .collect(Collectors.groupingBy(selfiePhoto -> selfiePhoto.getUserCollection()
                        .getCollectionItem()
                        .getId()));

        List<AlbumResponseDTO.AlbumResponse> albums = collectionItems.stream()
                .map(collectionItem -> toAlbumResponse(
                        collectionItem,
                        selfiePhotosByCollectionItemId.getOrDefault(collectionItem.getId(), Collections.emptyList()),
                        language
                ))
                .toList();

        return new AlbumResponseDTO.AlbumListResponse(albums);
    }

    public static AlbumResponseDTO.AlbumResponse toAlbumResponse(
            CollectionItem collectionItem,
            List<SelfiePhoto> selfiePhotos,
            String language
    ) {
        SelfiePhoto latestSelfiePhoto = selfiePhotos.isEmpty() ? null : selfiePhotos.get(0);

        return new AlbumResponseDTO.AlbumResponse(
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                resolveSpotName(collectionItem.getSpot(), language),
                latestSelfiePhoto == null ? null : toPhotoUrl(latestSelfiePhoto),
                (long) selfiePhotos.size(),
                selfiePhotos.isEmpty()
        );
    }

    public static AlbumResponseDTO.AlbumPhotoListResponse toAlbumPhotoListResponse(
            CollectionItem collectionItem,
            List<SelfiePhoto> selfiePhotos,
            String language
    ) {
        List<AlbumResponseDTO.AlbumPhotoResponse> photos = selfiePhotos.stream()
                .map(AlbumConverter::toAlbumPhotoResponse)
                .toList();

        return new AlbumResponseDTO.AlbumPhotoListResponse(
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                photos
        );
    }

    public static AlbumResponseDTO.AlbumPhotoResponse toAlbumPhotoResponse(SelfiePhoto selfiePhoto) {
        return new AlbumResponseDTO.AlbumPhotoResponse(
                selfiePhoto.getId(),
                toPhotoUrl(selfiePhoto),
                selfiePhoto.getTakenAt()
        );
    }

    public static AlbumResponseDTO.AlbumPhotoDetailResponse toAlbumPhotoDetailResponse(
            SelfiePhoto selfiePhoto,
            String language
    ) {
        CollectionItem collectionItem = selfiePhoto.getUserCollection().getCollectionItem();

        return new AlbumResponseDTO.AlbumPhotoDetailResponse(
                selfiePhoto.getId(),
                selfiePhoto.getUser().getId(),
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                resolveSpotName(collectionItem.getSpot(), language),
                toPhotoUrl(selfiePhoto),
                selfiePhoto.getTakenAt(),
                true
        );
    }

    public static String toPhotoUrl(SelfiePhoto selfiePhoto) {
        return "/api/selfie-photos/" + selfiePhoto.getId() + "/file";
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

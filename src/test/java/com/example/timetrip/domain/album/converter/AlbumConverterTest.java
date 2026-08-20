package com.example.timetrip.domain.album.converter;

import com.example.timetrip.domain.album.dto.AlbumResponseDTO;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.user.entity.User;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AlbumConverterTest {

    @Test
    void toAlbumListResponse_usesResolvedThumbnailUrl() {
        CollectionItem item = collectionItem();
        SelfiePhoto selfiePhoto = SelfiePhoto.builder()
                .id(10L)
                .userCollection(UserCollection.builder().collectionItem(item).build())
                .photoUrl("selfie/key.png")
                .takenAt(LocalDateTime.now())
                .build();

        AlbumResponseDTO.AlbumListResponse response = AlbumConverter.toAlbumListResponse(
                List.of(item),
                List.of(selfiePhoto),
                "ko",
                photo -> "https://signed.example.com/selfie-" + photo.getId()
        );

        assertThat(response.albums()).hasSize(1);
        assertThat(response.albums().get(0).thumbnailUrl()).isEqualTo("https://signed.example.com/selfie-10");
        assertThat(response.albums().get(0).isLocked()).isFalse();
    }

    @Test
    void toAlbumPhotoListResponse_usesResolvedPhotoUrls() {
        SelfiePhoto selfiePhoto = SelfiePhoto.builder()
                .id(11L)
                .photoUrl("selfie/key.png")
                .takenAt(LocalDateTime.now())
                .build();

        AlbumResponseDTO.AlbumPhotoListResponse response = AlbumConverter.toAlbumPhotoListResponse(
                collectionItem(),
                List.of(selfiePhoto),
                "ko",
                photo -> "https://signed.example.com/selfie-" + photo.getId()
        );

        assertThat(response.photos()).hasSize(1);
        assertThat(response.photos().get(0).photoUrl()).isEqualTo("https://signed.example.com/selfie-11");
    }

    @Test
    void toAlbumPhotoDetailResponse_usesResolvedPhotoUrl() {
        CollectionItem item = collectionItem();
        SelfiePhoto selfiePhoto = SelfiePhoto.builder()
                .id(12L)
                .user(User.builder().id(1L).build())
                .userCollection(UserCollection.builder().collectionItem(item).build())
                .photoUrl("selfie/key.png")
                .takenAt(LocalDateTime.now())
                .build();

        AlbumResponseDTO.AlbumPhotoDetailResponse response = AlbumConverter.toAlbumPhotoDetailResponse(
                selfiePhoto,
                "ko",
                "https://signed.example.com/selfie-12"
        );

        assertThat(response.photoUrl()).isEqualTo("https://signed.example.com/selfie-12");
    }

    private CollectionItem collectionItem() {
        return CollectionItem.builder()
                .id(1L)
                .nameKo("법왕")
                .spot(Spot.builder().id(1L).nameKo("부소산성").build())
                .build();
    }
}

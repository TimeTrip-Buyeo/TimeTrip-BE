package com.example.timetrip.domain.collage.converter;

import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.CollagePhoto;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.spot.entity.Spot;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CollageConverterTest {

    @Test
    void toSelfiePhotoOptionResponse_localizesCollectionItemAndSpotName() {
        Spot spot = Spot.builder().id(1L).nameKo("부여").nameEn("Buyeo").build();
        CollectionItem collectionItem = CollectionItem.builder()
                .id(2L)
                .spot(spot)
                .nameKo("계백장군")
                .nameEn("General Gyebaek")
                .build();
        UserCollection userCollection = UserCollection.builder().collectionItem(collectionItem).build();
        SelfiePhoto selfiePhoto = SelfiePhoto.builder()
                .id(4L)
                .userCollection(userCollection)
                .photoUrl("selfie-key.jpg")
                .takenAt(LocalDateTime.of(2026, 1, 1, 12, 0))
                .build();

        CollageResponseDTO.SelfiePhotoOptionResponse response =
                CollageConverter.toSelfiePhotoOptionResponse(selfiePhoto, "en", "https://signed.example.com/selfie-4");

        assertThat(response.selfiePhotoId()).isEqualTo(4L);
        assertThat(response.photoUrl()).isEqualTo("https://signed.example.com/selfie-4");
        assertThat(response.collectionItemId()).isEqualTo(2L);
        assertThat(response.collectionItemName()).isEqualTo("General Gyebaek");
        assertThat(response.spotId()).isEqualTo(1L);
        assertThat(response.spotName()).isEqualTo("Buyeo");
    }

    @Test
    void toSelfiePhotoOptionResponse_fallsBackToKoreanWhenLocalizedNameMissing() {
        Spot spot = Spot.builder().id(1L).nameKo("부여").build();
        CollectionItem collectionItem = CollectionItem.builder()
                .id(2L)
                .spot(spot)
                .nameKo("계백장군")
                .build();
        UserCollection userCollection = UserCollection.builder().collectionItem(collectionItem).build();
        SelfiePhoto selfiePhoto = SelfiePhoto.builder()
                .id(5L)
                .userCollection(userCollection)
                .photoUrl("x.jpg")
                .takenAt(LocalDateTime.now())
                .build();

        CollageResponseDTO.SelfiePhotoOptionResponse response =
                CollageConverter.toSelfiePhotoOptionResponse(selfiePhoto, "en", "https://signed.example.com/selfie-5");

        assertThat(response.collectionItemName()).isEqualTo("계백장군");
        assertThat(response.spotName()).isEqualTo("부여");
    }

    @Test
    void toCollageCreateResponse_mapsImageUrlFrameIdAndFrameImageUrl() {
        Frame frame = Frame.builder().id(9L).frameImageUrl("frame-key.png").build();
        Collage collage = Collage.builder()
                .id(10L)
                .frame(frame)
                .frameImageUrl("frame-key.png")
                .resultImageUrl("result-key.png")
                .createdAt(LocalDateTime.of(2026, 1, 1, 0, 0))
                .build();

        CollageResponseDTO.CollageCreateResponse response =
                CollageConverter.toCollageCreateResponse(collage, "https://signed.example.com/collage-10");

        assertThat(response.collageId()).isEqualTo(10L);
        assertThat(response.imageUrl()).isEqualTo("https://signed.example.com/collage-10");
        assertThat(response.frameId()).isEqualTo(9L);
        assertThat(response.frameImageUrl()).isEqualTo("frame-key.png");
        assertThat(response.shareable()).isTrue();
    }

    @Test
    void toCollageCreateResponse_frameFieldsNullWhenNoFrameSelected() {
        Collage collage = Collage.builder()
                .id(11L)
                .resultImageUrl("result-key.png")
                .createdAt(LocalDateTime.now())
                .build();

        CollageResponseDTO.CollageCreateResponse response =
                CollageConverter.toCollageCreateResponse(collage, "https://signed.example.com/collage-11");

        assertThat(response.frameId()).isNull();
        assertThat(response.frameImageUrl()).isNull();
    }

    @Test
    void toCollageDetailResponse_mapsPhotosInGivenOrder() {
        Collage collage = Collage.builder()
                .id(20L)
                .resultImageUrl("result-key.png")
                .createdAt(LocalDateTime.now())
                .build();
        SelfiePhoto first = SelfiePhoto.builder().id(1L).photoUrl("a.jpg").takenAt(LocalDateTime.now()).build();
        SelfiePhoto second = SelfiePhoto.builder().id(2L).photoUrl("b.jpg").takenAt(LocalDateTime.now()).build();
        CollagePhoto photo1 = CollagePhoto.builder().collage(collage).selfiePhoto(first).slotNumber((byte) 1).build();
        CollagePhoto photo2 = CollagePhoto.builder().collage(collage).selfiePhoto(second).slotNumber((byte) 2).build();

        CollageResponseDTO.CollageDetailResponse response =
                CollageConverter.toCollageDetailResponse(
                        collage,
                        List.of(photo1, photo2),
                        "https://signed.example.com/collage-20",
                        selfiePhoto -> "https://signed.example.com/selfie-" + selfiePhoto.getId()
                );

        assertThat(response.imageUrl()).isEqualTo("https://signed.example.com/collage-20");
        assertThat(response.photos()).hasSize(2);
        assertThat(response.photos().get(0).selfiePhotoId()).isEqualTo(1L);
        assertThat(response.photos().get(0).photoUrl()).isEqualTo("https://signed.example.com/selfie-1");
        assertThat(response.photos().get(0).slotNumber()).isEqualTo(1);
        assertThat(response.photos().get(1).selfiePhotoId()).isEqualTo(2L);
        assertThat(response.photos().get(1).slotNumber()).isEqualTo(2);
    }

    @Test
    void toCollageListResponse_mapsEachCollageToSummary() {
        Collage collage1 = Collage.builder().id(1L).resultImageUrl("a.png").createdAt(LocalDateTime.now()).build();
        Collage collage2 = Collage.builder().id(2L).resultImageUrl("b.png").createdAt(LocalDateTime.now()).build();

        CollageResponseDTO.CollageListResponse response =
                CollageConverter.toCollageListResponse(
                        List.of(collage1, collage2),
                        collage -> "https://signed.example.com/collage-" + collage.getId()
                );

        assertThat(response.collages()).hasSize(2);
        assertThat(response.collages().get(0).collageId()).isEqualTo(1L);
        assertThat(response.collages().get(0).thumbnailUrl()).isEqualTo("https://signed.example.com/collage-1");
        assertThat(response.collages().get(1).collageId()).isEqualTo(2L);
    }

    @Test
    void toFrameListResponse_mapsEachFrame() {
        Frame frame1 = Frame.builder().id(1L).name("클래식").frameImageUrl("classic.png").build();
        Frame frame2 = Frame.builder().id(2L).name("네온").frameImageUrl("neon.png").build();

        CollageResponseDTO.FrameListResponse response = CollageConverter.toFrameListResponse(List.of(frame1, frame2));

        assertThat(response.frames()).hasSize(2);
        assertThat(response.frames().get(0).frameId()).isEqualTo(1L);
        assertThat(response.frames().get(0).name()).isEqualTo("클래식");
        assertThat(response.frames().get(0).frameImageUrl()).isEqualTo("classic.png");
        assertThat(response.frames().get(1).frameId()).isEqualTo(2L);
    }
}

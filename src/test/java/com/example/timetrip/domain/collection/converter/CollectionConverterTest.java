package com.example.timetrip.domain.collection.converter;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class CollectionConverterTest {

    @Test
    void toCollectionItemListResponse_returnsCardImageUrlForLockedItemAndEncodesUrls() {
        CollectionItem item = CollectionItem.builder()
                .id(1L)
                .story(story())
                .spot(spot())
                .nameKo("백제 백성")
                .type(CollectionItem.ItemType.CHARACTER)
                .isCharacter(true)
                .cardImageUrl("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/백제 백성1.png")
                .beforeImageUrl("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/백제 백성_실루엣.png")
                .build();

        CollectionResponseDTO.CollectionItemListResponse response =
                CollectionConverter.toCollectionItemListResponse(List.of(item), Map.of(), "ko");

        CollectionResponseDTO.CollectionItemResponse itemResponse = response.items().get(0);
        assertThat(itemResponse.isAcquired()).isFalse();
        assertThat(itemResponse.cardImageUrl())
                .isEqualTo("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/%EB%B0%B1%EC%A0%9C%20%EB%B0%B1%EC%84%B11.png");
        assertThat(itemResponse.beforeImageUrl())
                .isEqualTo("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/%EB%B0%B1%EC%A0%9C%20%EB%B0%B1%EC%84%B1_%EC%8B%A4%EB%A3%A8%EC%97%A3.png");
    }

    @Test
    void toCollectionItemPoseListResponse_encodesPoseImageUrls() {
        CollectionItemPose pose = CollectionItemPose.builder()
                .id(1L)
                .nameKo("승려 도림 프레임 1")
                .poseImageUrl("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/승려 도림1.png")
                .thumbnailUrl("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/승려 도림1.png")
                .sortOrder(1)
                .build();

        CollectionResponseDTO.CollectionItemPoseListResponse response =
                CollectionConverter.toCollectionItemPoseListResponse(1L, List.of(pose), "ko");

        CollectionResponseDTO.CollectionItemPoseResponse poseResponse = response.poses().get(0);
        assertThat(poseResponse.poseImageUrl())
                .isEqualTo("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/%EC%8A%B9%EB%A0%A4%20%EB%8F%84%EB%A6%BC1.png");
        assertThat(poseResponse.thumbnailUrl())
                .isEqualTo("https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/collection/character/%EC%8A%B9%EB%A0%A4%20%EB%8F%84%EB%A6%BC1.png");
    }

    private Story story() {
        return Story.builder()
                .id(1L)
                .spot(spot())
                .storyType(Story.StoryType.SPECIAL)
                .titleKo("왕실 의례")
                .build();
    }

    private Spot spot() {
        return Spot.builder()
                .id(1L)
                .nameKo("부소산성")
                .address("충청남도 부여군")
                .location(Spot.toPoint(36.281, 126.912))
                .spotType(Spot.SpotType.MAIN)
                .build();
    }
}

package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.repository.CollectionItemPoseRepository;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.user.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CollectionQueryServiceImplTest {

    @Mock
    private StoryRepository storyRepository;
    @Mock
    private SpotRepository spotRepository;
    @Mock
    private CollectionItemRepository collectionItemRepository;
    @Mock
    private CollectionItemPoseRepository collectionItemPoseRepository;
    @Mock
    private UserCollectionRepository userCollectionRepository;
    @Mock
    private AudioFileRepository audioFileRepository;

    @InjectMocks
    private CollectionQueryServiceImpl collectionQueryService;

    private final User user = User.builder().id(1L).build();
    private final Spot spot = Spot.builder().id(100L).build();

    @Test
    void getStoryTopics_batchesItemAndAcquiredLookups_insteadOfPerStoryQueries() {
        Story story1 = story(1L);
        Story story2 = story(2L);
        when(storyRepository.findAllByOrderByIdAsc()).thenReturn(List.of(story1, story2));

        CollectionItem item1 = collectionItem(11L, story1, "card1.png");
        CollectionItem item2 = collectionItem(12L, story1, "card2.png");
        CollectionItem item3 = collectionItem(21L, story2, "card3.png");
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L, 2L)))
                .thenReturn(List.of(item1, item2, item3));

        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(1L, List.of(11L, 12L, 21L)))
                .thenReturn(List.of(acquired(item1)));

        CollectionResponseDTO.StoryTopicListResponse response =
                collectionQueryService.getStoryTopics(user, null, null, "ko");

        assertThat(response.stories()).hasSize(2);
        CollectionResponseDTO.StoryTopicResponse topic1 = response.stories().get(0);
        assertThat(topic1.storyId()).isEqualTo(1L);
        assertThat(topic1.totalCollectionCount()).isEqualTo(2);
        assertThat(topic1.acquiredCollectionCount()).isEqualTo(1);
        assertThat(topic1.thumbnailUrl()).isEqualTo("card1.png");

        CollectionResponseDTO.StoryTopicResponse topic2 = response.stories().get(1);
        assertThat(topic2.storyId()).isEqualTo(2L);
        assertThat(topic2.totalCollectionCount()).isEqualTo(1);
        assertThat(topic2.acquiredCollectionCount()).isEqualTo(0);
        assertThat(topic2.thumbnailUrl()).isNull();

        // N+1 회귀 방지: 스토리 개수와 무관하게 아이템/획득여부 조회는 각각 1번만 호출되어야 한다.
        verify(collectionItemRepository, times(1)).findAllByStoryIdInOrderByIdAsc(anyList());
        verify(userCollectionRepository, times(1)).findAllByUserIdAndCollectionItemIdIn(anyLong(), anyList());
        verify(collectionItemRepository, never()).findAllByStoryIdOrderByIdAsc(anyLong());
    }

    @Test
    void getStoryTopics_withNoStories_skipsBatchQueries() {
        when(storyRepository.findAllByOrderByIdAsc()).thenReturn(List.of());

        CollectionResponseDTO.StoryTopicListResponse response =
                collectionQueryService.getStoryTopics(user, null, null, "ko");

        assertThat(response.stories()).isEmpty();
        verify(collectionItemRepository, never()).findAllByStoryIdInOrderByIdAsc(anyList());
        verify(userCollectionRepository, never()).findAllByUserIdAndCollectionItemIdIn(anyLong(), anyList());
    }

    private Story story(Long id) {
        return Story.builder().id(id).spot(spot).storyType(Story.StoryType.NORMAL).titleKo("스토리" + id).build();
    }

    private CollectionItem collectionItem(Long id, Story story, String cardImageUrl) {
        return CollectionItem.builder()
                .id(id)
                .story(story)
                .spot(spot)
                .nameKo("아이템" + id)
                .type(CollectionItem.ItemType.ARTIFACT)
                .isCharacter(false)
                .cardImageUrl(cardImageUrl)
                .build();
    }

    private UserCollection acquired(CollectionItem item) {
        return UserCollection.builder()
                .id(item.getId() + 1000)
                .user(user)
                .collectionItem(item)
                .acquiredAt(LocalDateTime.now())
                .build();
    }
}

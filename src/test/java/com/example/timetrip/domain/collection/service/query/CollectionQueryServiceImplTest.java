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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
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
        assertThat(topic1.storyIds()).containsExactly(1L);
        assertThat(topic1.totalCollectionCount()).isEqualTo(2);
        assertThat(topic1.acquiredCollectionCount()).isEqualTo(1);
        assertThat(topic1.thumbnailUrl()).isEqualTo("card1.png");

        CollectionResponseDTO.StoryTopicResponse topic2 = response.stories().get(1);
        assertThat(topic2.storyIds()).containsExactly(2L);
        assertThat(topic2.totalCollectionCount()).isEqualTo(1);
        assertThat(topic2.acquiredCollectionCount()).isEqualTo(0);
        assertThat(topic2.thumbnailUrl()).isNull();

        // N+1 회귀 방지: 스토리 개수와 무관하게 아이템/획득여부 조회는 각각 1번만 호출되어야 한다.
        verify(collectionItemRepository, times(1)).findAllByStoryIdInOrderByIdAsc(anyList());
        verify(userCollectionRepository, times(1)).findAllByUserIdAndCollectionItemIdIn(anyLong(), anyList());
        verify(collectionItemRepository, never()).findAllByStoryIdOrderByIdAsc(anyLong());
    }

    @Test
    void getStoryTopics_withInterleavedItemIdsAcrossStories_groupsAndOrdersPerStoryCorrectly() {
        // 배치 조회는 storyId가 아닌 id 기준 전역 정렬이라, 같은 스토리의 아이템이 결과 리스트에서
        // 서로 떨어져(인터리빙) 반환될 수 있다. groupingBy 이후에도 스토리별 순서/집계가
        // 올바른지, 그리고 획득 여부가 스토리 경계를 넘어 섞이지 않는지 검증한다.
        Story story1 = story(1L);
        Story story2 = story(2L);
        when(storyRepository.findAllByOrderByIdAsc()).thenReturn(List.of(story1, story2));

        CollectionItem itemA = collectionItem(10L, story1, "A.png");
        CollectionItem itemB = collectionItem(20L, story2, "B.png");
        CollectionItem itemC = collectionItem(30L, story1, "C.png");
        CollectionItem itemD = collectionItem(40L, story2, "D.png");
        // 리포지토리는 storyId와 무관하게 id 오름차순으로 반환한다: A(story1) B(story2) C(story1) D(story2)
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L, 2L)))
                .thenReturn(List.of(itemA, itemB, itemC, itemD));

        // story1은 뒤쪽 아이템(C)만, story2는 앞쪽 아이템(B)만 획득한 상태로 설정.
        // 조회에 넘어가는 id 리스트는 storyId로 그룹핑된 뒤 평탄화되므로 원본 id 오름차순과
        // 다를 수 있다(WHERE id IN 조회라 순서는 결과에 영향 없음) -> 정확한 순서에 의존하지 않고 매칭한다.
        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(eq(1L), anyList()))
                .thenReturn(List.of(acquired(itemC), acquired(itemB)));

        CollectionResponseDTO.StoryTopicListResponse response =
                collectionQueryService.getStoryTopics(user, null, null, "ko");

        CollectionResponseDTO.StoryTopicResponse topic1 = response.stories().get(0);
        assertThat(topic1.storyIds()).containsExactly(1L);
        assertThat(topic1.totalCollectionCount()).isEqualTo(2);
        assertThat(topic1.acquiredCollectionCount()).isEqualTo(1);
        // story1 소속 아이템은 [A(id10), C(id30)] 순서 유지, 그 중 획득한 건 C뿐이므로 썸네일은 C
        assertThat(topic1.thumbnailUrl()).isEqualTo("C.png");

        CollectionResponseDTO.StoryTopicResponse topic2 = response.stories().get(1);
        assertThat(topic2.storyIds()).containsExactly(2L);
        assertThat(topic2.totalCollectionCount()).isEqualTo(2);
        assertThat(topic2.acquiredCollectionCount()).isEqualTo(1);
        // story2 소속 아이템은 [B(id20), D(id40)] 순서 유지, 그 중 획득한 건 B뿐이므로 썸네일은 B
        assertThat(topic2.thumbnailUrl()).isEqualTo("B.png");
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

    @Test
    void getStoryTopics_groupsStoriesSharingSameTopicKo_intoSingleTopicCard() {
        Story story1 = story(1L, "1~2월 왕실의례, 사찰 창건");
        Story story2 = story(2L, "1~2월 왕실의례, 사찰 창건");
        Story story3 = story(3L, null);
        when(storyRepository.findAllByOrderByIdAsc()).thenReturn(List.of(story1, story2, story3));

        CollectionItem item1 = collectionItem(11L, story1, "card1.png");
        CollectionItem item2 = collectionItem(21L, story2, "card2.png");
        CollectionItem item3 = collectionItem(31L, story3, "card3.png");
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L, 2L, 3L)))
                .thenReturn(List.of(item1, item2, item3));

        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(1L, List.of(11L, 21L, 31L)))
                .thenReturn(List.of(acquired(item1)));

        CollectionResponseDTO.StoryTopicListResponse response =
                collectionQueryService.getStoryTopics(user, null, null, "ko");

        // topicKo가 같은 story1/story2는 카드 1개로 묶이고, totalCollectionCount/acquiredCollectionCount는 합산된다.
        assertThat(response.stories()).hasSize(2);

        CollectionResponseDTO.StoryTopicResponse groupedTopic = response.stories().get(0);
        assertThat(groupedTopic.storyIds()).containsExactly(1L, 2L);
        assertThat(groupedTopic.title()).isEqualTo("1~2월 왕실의례, 사찰 창건");
        assertThat(groupedTopic.totalCollectionCount()).isEqualTo(2);
        assertThat(groupedTopic.acquiredCollectionCount()).isEqualTo(1);
        assertThat(groupedTopic.thumbnailUrl()).isEqualTo("card1.png");

        // topicKo가 없는 story3는 자기 자신만으로 별도 카드가 되고, title은 자기 자신의 titleKo로 폴백한다.
        CollectionResponseDTO.StoryTopicResponse ungroupedTopic = response.stories().get(1);
        assertThat(ungroupedTopic.storyIds()).containsExactly(3L);
        assertThat(ungroupedTopic.title()).isEqualTo("스토리3");
        assertThat(ungroupedTopic.totalCollectionCount()).isEqualTo(1);
        assertThat(ungroupedTopic.acquiredCollectionCount()).isEqualTo(0);
    }

    @Test
    void getStoryTopics_withSameTopicKoButDifferentMonths_keepsTopicsSeparated() {
        Story story1 = story(1L, "같은 주제", 1, 2);
        Story story2 = story(2L, "같은 주제", 3, 4);
        when(storyRepository.findAllByOrderByIdAsc()).thenReturn(List.of(story1, story2));

        CollectionItem item1 = collectionItem(11L, story1, "card1.png");
        CollectionItem item2 = collectionItem(21L, story2, "card2.png");
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L, 2L)))
                .thenReturn(List.of(item1, item2));
        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(1L, List.of(11L, 21L)))
                .thenReturn(List.of(acquired(item1), acquired(item2)));

        CollectionResponseDTO.StoryTopicListResponse response =
                collectionQueryService.getStoryTopics(user, null, null, "ko");

        assertThat(response.stories()).hasSize(2);
        assertThat(response.stories().get(0).storyIds()).containsExactly(1L);
        assertThat(response.stories().get(1).storyIds()).containsExactly(2L);
    }

    @Test
    void getCollectionItems_withTopicStory_returnsAllItemsInSameTopic() {
        Story story1 = story(1L, "사비 천도와 왕도의 시작");
        Story story2 = story(2L, "사비 천도와 왕도의 시작");
        when(storyRepository.findById(1L)).thenReturn(Optional.of(story1));
        when(storyRepository.findAllByStoryTypeAndTopicKoAndStartMonthAndEndMonthOrderByIdAsc(
                Story.StoryType.NORMAL, "사비 천도와 왕도의 시작", 3, 4
        )).thenReturn(List.of(story1, story2));

        CollectionItem item1 = collectionItem(11L, story1, "card1.png");
        CollectionItem item2 = collectionItem(21L, story2, "card2.png");
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L, 2L)))
                .thenReturn(List.of(item1, item2));
        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(1L, List.of(11L, 21L)))
                .thenReturn(List.of(acquired(item2)));

        CollectionResponseDTO.CollectionItemListResponse response =
                collectionQueryService.getCollectionItems(user, 1L, null, null, "ko");

        assertThat(response.items()).hasSize(2);
        assertThat(response.items()).extracting(CollectionResponseDTO.CollectionItemResponse::collectionItemId)
                .containsExactly(11L, 21L);
        assertThat(response.items()).extracting(CollectionResponseDTO.CollectionItemResponse::isAcquired)
                .containsExactly(false, true);
    }

    @Test
    void getCollectionItems_withoutTopic_returnsOnlyRequestedStoryItems() {
        Story story = story(1L, null);
        when(storyRepository.findById(1L)).thenReturn(Optional.of(story));

        CollectionItem item = collectionItem(11L, story, "card1.png");
        when(collectionItemRepository.findAllByStoryIdInOrderByIdAsc(List.of(1L)))
                .thenReturn(List.of(item));
        when(userCollectionRepository.findAllByUserIdAndCollectionItemIdIn(1L, List.of(11L)))
                .thenReturn(List.of());

        CollectionResponseDTO.CollectionItemListResponse response =
                collectionQueryService.getCollectionItems(user, 1L, null, null, "ko");

        assertThat(response.items()).hasSize(1);
        assertThat(response.items().get(0).collectionItemId()).isEqualTo(11L);
        verify(storyRepository, never())
                .findAllByStoryTypeAndTopicKoAndStartMonthAndEndMonthOrderByIdAsc(any(), any(), any(), any());
    }

    private Story story(Long id) {
        return story(id, null);
    }

    private Story story(Long id, String topicKo) {
        return story(id, topicKo, 3, 4);
    }

    private Story story(Long id, String topicKo, Integer startMonth, Integer endMonth) {
        return Story.builder().id(id).spot(spot).storyType(Story.StoryType.NORMAL)
                .titleKo("스토리" + id).topicKo(topicKo).startMonth(startMonth).endMonth(endMonth).build();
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

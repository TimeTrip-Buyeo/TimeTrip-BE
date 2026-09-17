package com.example.timetrip.domain.collection.service.command;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.user.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CollectionCommandServiceImplTest {

    @Mock
    private CollectionItemRepository collectionItemRepository;
    @Mock
    private UserCollectionRepository userCollectionRepository;

    @InjectMocks
    private CollectionCommandServiceImpl collectionCommandService;

    private final User user = User.builder().id(1L).build();

    @Test
    void acquireItem_throwsWhenItemNotFound() {
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> collectionCommandService.acquireItem(user, 10L, "ko"))
                .isInstanceOf(CollectionException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND);

        verify(userCollectionRepository, never()).save(any());
    }

    @Test
    void acquireItem_succeedsWhenItemIsCharacter() {
        CollectionItem item = collectionItem(10L, true); // isCharacter = true
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(user.getId(), 10L))
                .thenReturn(Optional.empty());
        when(userCollectionRepository.save(any(UserCollection.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CollectionResponseDTO.CollectionItemAcquireResponse response =
                collectionCommandService.acquireItem(user, 10L, "ko");

        assertThat(response).isNotNull();
        verify(userCollectionRepository, times(1)).save(any(UserCollection.class));
    }


    @Test
    void acquireItem_throwsWhenAlreadyAcquired() {
        CollectionItem item = collectionItem(10L, false);
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L))
                .thenReturn(Optional.of(com.example.timetrip.domain.collection.entity.UserCollection.builder().id(99L).build()));

        assertThatThrownBy(() -> collectionCommandService.acquireItem(user, 10L, "ko"))
                .isInstanceOf(CollectionException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollectionErrorCode.COLLECTION_ITEM_ALREADY_ACQUIRED);

        verify(userCollectionRepository, never()).save(any());
    }

    @Test
    void acquireItem_success_savesAndReturnsResponse() {
        CollectionItem item = collectionItem(10L, false);
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L)).thenReturn(Optional.empty());
        when(userCollectionRepository.save(any())).thenAnswer(invocation -> {
            com.example.timetrip.domain.collection.entity.UserCollection toSave = invocation.getArgument(0);
            return com.example.timetrip.domain.collection.entity.UserCollection.builder()
                    .id(500L)
                    .user(toSave.getUser())
                    .collectionItem(toSave.getCollectionItem())
                    .acquiredAt(toSave.getAcquiredAt())
                    .build();
        });

        CollectionResponseDTO.CollectionItemAcquireResponse response = collectionCommandService.acquireItem(user, 10L, "ko");

        assertThat(response.userCollectionId()).isEqualTo(500L);
        assertThat(response.collectionItemId()).isEqualTo(10L);
    }

    @Test
    void acquireItem_throwsAlreadyAcquired_whenConcurrentSaveViolatesUniqueConstraint() {
        // 동시에 두 번 호출되면 findFirst...isPresent() 체크는 둘 다 통과할 수 있으므로,
        // save() 시점의 유니크 제약 위반을 잡아 409로 변환하는지 검증한다.
        CollectionItem item = collectionItem(10L, false);
        when(collectionItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 10L)).thenReturn(Optional.empty());
        when(userCollectionRepository.save(any())).thenThrow(new DataIntegrityViolationException("uk_user_collection_user_item"));

        assertThatThrownBy(() -> collectionCommandService.acquireItem(user, 10L, "ko"))
                .isInstanceOf(CollectionException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", CollectionErrorCode.COLLECTION_ITEM_ALREADY_ACQUIRED);
    }

    private CollectionItem collectionItem(Long id, boolean isCharacter) {
        return CollectionItem.builder()
                .id(id)
                .nameKo("아이템")
                .type(isCharacter ? CollectionItem.ItemType.CHARACTER : CollectionItem.ItemType.ARTIFACT)
                .isCharacter(isCharacter)
                .build();
    }
}

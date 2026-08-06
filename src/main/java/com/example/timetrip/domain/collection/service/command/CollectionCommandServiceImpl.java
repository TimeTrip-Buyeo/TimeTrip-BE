package com.example.timetrip.domain.collection.service.command;

import com.example.timetrip.domain.collection.converter.CollectionConverter;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class CollectionCommandServiceImpl implements CollectionCommandService {

    private final CollectionItemRepository collectionItemRepository;
    private final UserCollectionRepository userCollectionRepository;

    @Override
    public CollectionResponseDTO.CollectionItemAcquireResponse acquireItem(User user, Long collectionItemId) {
        CollectionItem item = collectionItemRepository.findById(collectionItemId)
                .orElseThrow(() -> new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND));

        // CHARACTER는 셀카 촬영 흐름(SelfiePhotoCommandService)에서만 획득 처리한다.
        if (item.getIsCharacter()) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_ACQUIRABLE);
        }

        if (userCollectionRepository.findFirstByUserIdAndCollectionItemId(user.getId(), collectionItemId).isPresent()) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_ALREADY_ACQUIRED);
        }

        UserCollection userCollection;
        try {
            userCollection = userCollectionRepository.save(UserCollection.builder()
                    .user(user)
                    .collectionItem(item)
                    .acquiredAt(LocalDateTime.now())
                    .build());
        } catch (DataIntegrityViolationException e) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_ALREADY_ACQUIRED);
        }

        return CollectionConverter.toCollectionItemAcquireResponse(userCollection, user.getLanguage());
    }
}

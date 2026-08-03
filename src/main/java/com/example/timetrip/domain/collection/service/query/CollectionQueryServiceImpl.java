package com.example.timetrip.domain.collection.service.query;

import com.example.timetrip.domain.collection.converter.CollectionConverter;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.collection.exception.CollectionErrorCode;
import com.example.timetrip.domain.collection.exception.CollectionException;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.CollectionItemPoseRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CollectionQueryServiceImpl implements CollectionQueryService {

    private final SpotRepository spotRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final CollectionItemPoseRepository collectionItemPoseRepository;
    private final UserCollectionRepository userCollectionRepository;

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.CollectionItemListResponse getCollectionItems(
            User user,
            Long spotId,
            CollectionItem.ItemType type,
            String language
    ) {
        if (!spotRepository.existsById(spotId)) {
            throw new SpotException(SpotErrorCode.SPOT_NOT_FOUND);
        }

        List<CollectionItem> collectionItems = type == null
                ? collectionItemRepository.findAllBySpotIdOrderByIdAsc(spotId)
                : collectionItemRepository.findAllBySpotIdAndTypeOrderByIdAsc(spotId, type);

        Set<Long> acquiredItemIds = findAcquiredItemIds(user.getId(), collectionItems);
        return CollectionConverter.toCollectionItemListResponse(spotId, collectionItems, acquiredItemIds, language);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionResponseDTO.CollectionItemPoseListResponse getCollectionItemPoses(
            Long spotId,
            Long collectionItemId,
            String language
    ) {
        if (!spotRepository.existsById(spotId)) {
            throw new SpotException(SpotErrorCode.SPOT_NOT_FOUND);
        }
        if (!collectionItemRepository.existsByIdAndSpotId(collectionItemId, spotId)) {
            throw new CollectionException(CollectionErrorCode.COLLECTION_ITEM_NOT_FOUND);
        }

        List<CollectionItemPose> poses = collectionItemPoseRepository
                .findAllByCollectionItemIdOrderBySortOrderAscIdAsc(collectionItemId);

        return CollectionConverter.toCollectionItemPoseListResponse(collectionItemId, poses, language);
    }

    private Set<Long> findAcquiredItemIds(Long userId, List<CollectionItem> collectionItems) {
        List<Long> itemIds = collectionItems.stream()
                .map(CollectionItem::getId)
                .toList();

        if (itemIds.isEmpty()) {
            return Set.of();
        }

        return new HashSet<>(userCollectionRepository.findAcquiredItemIds(userId, itemIds));
    }
}

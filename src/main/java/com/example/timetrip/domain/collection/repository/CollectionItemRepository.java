package com.example.timetrip.domain.collection.repository;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CollectionItemRepository extends JpaRepository<CollectionItem, Long> {

    List<CollectionItem> findAllBySpotIdOrderByIdAsc(Long spotId);

    List<CollectionItem> findAllBySpotIdAndTypeOrderByIdAsc(Long spotId, CollectionItem.ItemType type);

    Optional<CollectionItem> findByIdAndSpotIdAndStoryId(Long id, Long spotId, Long storyId);

    boolean existsByIdAndSpotId(Long id, Long spotId);
}

package com.example.timetrip.domain.collection.repository;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface CollectionItemRepository extends JpaRepository<CollectionItem, Long> {

    @EntityGraph(attributePaths = {"spot"})
    List<CollectionItem> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = {"spot"})
    Optional<CollectionItem> findById(Long id);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdOrderByIdAsc(Long storyId);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdInOrderByIdAsc(List<Long> storyIds);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdInAndTypeOrderByIdAsc(List<Long> storyIds, CollectionItem.ItemType type);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdInAndSpotIdOrderByIdAsc(List<Long> storyIds, Long spotId);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdInAndSpotIdAndTypeOrderByIdAsc(
            List<Long> storyIds,
            Long spotId,
            CollectionItem.ItemType type
    );

    // 스토리 1개당 도감아이템 1개 전제 (타임슬립 AR 카메라 화면용)
    Optional<CollectionItem> findFirstByStoryIdOrderByIdAsc(Long storyId);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdAndTypeOrderByIdAsc(Long storyId, CollectionItem.ItemType type);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdAndSpotIdOrderByIdAsc(Long storyId, Long spotId);

    @EntityGraph(attributePaths = {"story", "spot"})
    List<CollectionItem> findAllByStoryIdAndSpotIdAndTypeOrderByIdAsc(
            Long storyId,
            Long spotId,
            CollectionItem.ItemType type
    );

    List<CollectionItem> findAllBySpotIdOrderByIdAsc(Long spotId);

    List<CollectionItem> findAllBySpotIdAndTypeOrderByIdAsc(Long spotId, CollectionItem.ItemType type);

    Optional<CollectionItem> findByIdAndSpotIdAndStoryId(Long id, Long spotId, Long storyId);

    boolean existsByIdAndSpotId(Long id, Long spotId);

    boolean existsByIdAndStoryId(Long id, Long storyId);
}

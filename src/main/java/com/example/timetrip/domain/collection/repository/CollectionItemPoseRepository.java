package com.example.timetrip.domain.collection.repository;

import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CollectionItemPoseRepository extends JpaRepository<CollectionItemPose, Long> {

    List<CollectionItemPose> findAllByCollectionItemIdOrderBySortOrderAscIdAsc(Long collectionItemId);

    Optional<CollectionItemPose> findByIdAndCollectionItemId(Long id, Long collectionItemId);
}

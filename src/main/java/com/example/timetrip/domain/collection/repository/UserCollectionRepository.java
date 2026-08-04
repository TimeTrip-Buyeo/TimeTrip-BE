package com.example.timetrip.domain.collection.repository;

import com.example.timetrip.domain.collection.entity.UserCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserCollectionRepository extends JpaRepository<UserCollection, Long> {

    Optional<UserCollection> findFirstByUserIdAndCollectionItemId(Long userId, Long collectionItemId);

    @Query("""
            select userCollection
            from UserCollection userCollection
            join fetch userCollection.collectionItem collectionItem
            where userCollection.user.id = :userId
              and collectionItem.id in :collectionItemIds
            """)
    List<UserCollection> findAllByUserIdAndCollectionItemIdIn(
            @Param("userId") Long userId,
            @Param("collectionItemIds") List<Long> collectionItemIds
    );

    @Query("""
            select userCollection.collectionItem.id
            from UserCollection userCollection
            where userCollection.user.id = :userId
              and userCollection.collectionItem.id in :collectionItemIds
            """)
    List<Long> findAcquiredItemIds(
            @Param("userId") Long userId,
            @Param("collectionItemIds") List<Long> collectionItemIds
    );
}

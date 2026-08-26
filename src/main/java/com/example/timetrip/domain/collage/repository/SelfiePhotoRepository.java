package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SelfiePhotoRepository extends JpaRepository<SelfiePhoto, Long> {

    @Query("select selfiePhoto from SelfiePhoto selfiePhoto join fetch selfiePhoto.user where selfiePhoto.id = :id")
    Optional<SelfiePhoto> findByIdWithUser(@Param("id") Long id);

    // 탈퇴 시 정리용. 엔티티를 통째로 로드하면 영속성 컨텍스트에 stale 상태로 남아
    // 뒤이은 벌크 delete/entity delete와 얽혀 flush 시점에 문제가 생길 수 있어, 필요한 값만 스칼라로 뽑는다.
    @Query("select selfiePhoto.photoUrl from SelfiePhoto selfiePhoto where selfiePhoto.user.id = :userId")
    List<String> findPhotoUrlsByUserId(@Param("userId") Long userId);

    @Modifying
    @Query("delete from SelfiePhoto selfiePhoto where selfiePhoto.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);

    @Query("""
            select selfiePhoto
            from SelfiePhoto selfiePhoto
            join fetch selfiePhoto.userCollection userCollection
            join fetch userCollection.collectionItem collectionItem
            join fetch collectionItem.spot
            where selfiePhoto.user.id = :userId
            order by selfiePhoto.takenAt desc, selfiePhoto.id desc
            """)
    List<SelfiePhoto> findAllByUserIdWithAlbumData(@Param("userId") Long userId);

    @Query("""
            select selfiePhoto
            from SelfiePhoto selfiePhoto
            join fetch selfiePhoto.userCollection userCollection
            join fetch userCollection.collectionItem collectionItem
            join fetch collectionItem.spot
            where selfiePhoto.user.id = :userId
              and collectionItem.id = :collectionItemId
            order by selfiePhoto.takenAt desc, selfiePhoto.id desc
            """)
    List<SelfiePhoto> findAllByUserIdAndCollectionItemIdWithAlbumData(
            @Param("userId") Long userId,
            @Param("collectionItemId") Long collectionItemId
    );

    @Query("""
            select selfiePhoto
            from SelfiePhoto selfiePhoto
            join fetch selfiePhoto.user
            join fetch selfiePhoto.userCollection userCollection
            join fetch userCollection.collectionItem collectionItem
            join fetch collectionItem.spot
            where selfiePhoto.id = :id
            """)
    Optional<SelfiePhoto> findByIdWithAlbumData(@Param("id") Long id);

    @Query("""
            select selfiePhoto
            from SelfiePhoto selfiePhoto
            join fetch selfiePhoto.userCollection userCollection
            join fetch userCollection.collectionItem collectionItem
            join fetch collectionItem.spot spot
            where selfiePhoto.user.id = :userId
              and spot.id = :spotId
            order by selfiePhoto.takenAt desc, selfiePhoto.id desc
            """)
    List<SelfiePhoto> findAllByUserIdAndSpotIdWithAlbumData(
            @Param("userId") Long userId,
            @Param("spotId") Long spotId
    );

    @Query("""
            select selfiePhoto
            from SelfiePhoto selfiePhoto
            join fetch selfiePhoto.user
            where selfiePhoto.id in :ids
            """)
    List<SelfiePhoto> findAllByIdInWithUser(@Param("ids") List<Long> ids);
}

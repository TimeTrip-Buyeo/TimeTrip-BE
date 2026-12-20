package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.CollagePhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CollagePhotoRepository extends JpaRepository<CollagePhoto, Long> {

    @Modifying
    @Query("delete from CollagePhoto collagePhoto where collagePhoto.selfiePhoto.id = :selfiePhotoId")
    void deleteAllBySelfiePhotoId(@Param("selfiePhotoId") Long selfiePhotoId);

    @Query("""
            select collagePhoto
            from CollagePhoto collagePhoto
            join fetch collagePhoto.selfiePhoto selfiePhoto
            where collagePhoto.collage.id = :collageId
            order by collagePhoto.slotNumber asc
            """)
    List<CollagePhoto> findAllByCollageIdOrderBySlotNumberAsc(@Param("collageId") Long collageId);

    // CollagePhoto는 collage_id로만 삭제해도 충분하다 - selfie_photo_id가 가리키는 SelfiePhoto는
    // 항상 같은 유저의 콜라주에 쓰인 것이라 collageIds 범위 안에서 이미 함께 정리된다.
    @Modifying
    @Query("delete from CollagePhoto collagePhoto where collagePhoto.collage.id in :collageIds")
    void deleteAllByCollageIdIn(@Param("collageIds") List<Long> collageIds);
}

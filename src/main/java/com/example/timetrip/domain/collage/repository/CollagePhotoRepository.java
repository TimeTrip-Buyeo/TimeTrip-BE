package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.CollagePhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CollagePhotoRepository extends JpaRepository<CollagePhoto, Long> {

    @Query("""
            select collagePhoto
            from CollagePhoto collagePhoto
            join fetch collagePhoto.selfiePhoto selfiePhoto
            where collagePhoto.collage.id = :collageId
            order by collagePhoto.slotNumber asc
            """)
    List<CollagePhoto> findAllByCollageIdOrderBySlotNumberAsc(@Param("collageId") Long collageId);
}

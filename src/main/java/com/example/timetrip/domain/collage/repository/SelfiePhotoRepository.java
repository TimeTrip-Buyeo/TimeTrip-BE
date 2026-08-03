package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SelfiePhotoRepository extends JpaRepository<SelfiePhoto, Long> {

    @Query("select selfiePhoto from SelfiePhoto selfiePhoto join fetch selfiePhoto.user where selfiePhoto.id = :id")
    Optional<SelfiePhoto> findByIdWithUser(@Param("id") Long id);
}

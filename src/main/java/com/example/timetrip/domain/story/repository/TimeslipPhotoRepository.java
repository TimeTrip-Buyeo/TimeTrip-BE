package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TimeslipPhotoRepository extends JpaRepository<TimeslipPhoto, Long> {

    @Query("select timeslipPhoto from TimeslipPhoto timeslipPhoto join fetch timeslipPhoto.user where timeslipPhoto.id = :id")
    Optional<TimeslipPhoto> findByIdWithUser(@Param("id") Long id);

    List<TimeslipPhoto> findAllByUserId(Long userId);

    @Modifying
    @Query("delete from TimeslipPhoto timeslipPhoto where timeslipPhoto.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}

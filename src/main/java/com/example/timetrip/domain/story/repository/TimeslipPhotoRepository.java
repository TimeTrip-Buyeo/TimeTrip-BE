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

    // 탈퇴 시 정리용. 엔티티를 통째로 로드하면 영속성 컨텍스트에 stale 상태로 남아
    // 뒤이은 벌크 delete/entity delete와 얽혀 flush 시점에 문제가 생길 수 있어, 필요한 값만 스칼라로 뽑는다.
    @Query("select timeslipPhoto.resultPhotoUrl from TimeslipPhoto timeslipPhoto where timeslipPhoto.user.id = :userId")
    List<String> findResultPhotoUrlsByUserId(@Param("userId") Long userId);

    @Modifying
    @Query("delete from TimeslipPhoto timeslipPhoto where timeslipPhoto.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}

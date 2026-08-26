package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.Collage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CollageRepository extends JpaRepository<Collage, Long> {

    @Query("""
            select collage
            from Collage collage
            where collage.user.id = :userId
            order by collage.createdAt desc, collage.id desc
            """)
    List<Collage> findAllByUserIdOrderByCreatedAtDesc(@Param("userId") Long userId);

    // 탈퇴 시 정리용. 엔티티를 통째로 로드하면 영속성 컨텍스트에 stale 상태로 남아
    // 뒤이은 벌크 delete/entity delete와 얽혀 flush 시점에 문제가 생길 수 있어, 필요한 값만 스칼라로 뽑는다.
    @Query("select collage.id from Collage collage where collage.user.id = :userId")
    List<Long> findIdsByUserId(@Param("userId") Long userId);

    @Query("select collage.resultImageUrl from Collage collage where collage.user.id = :userId")
    List<String> findResultImageUrlsByUserId(@Param("userId") Long userId);

    @Modifying
    @Query("delete from Collage collage where collage.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);

    @Query("""
            select collage
            from Collage collage
            join fetch collage.user
            where collage.id = :id
            """)
    Optional<Collage> findByIdWithUser(@Param("id") Long id);
}

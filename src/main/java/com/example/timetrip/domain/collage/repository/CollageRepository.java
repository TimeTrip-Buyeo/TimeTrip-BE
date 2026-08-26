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

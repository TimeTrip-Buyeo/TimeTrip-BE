package com.example.timetrip.domain.spot.repository;

import com.example.timetrip.domain.spot.entity.Spot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SpotRepository extends JpaRepository<Spot, Long> {

    List<Spot> findAllByOrderByIdAsc();

    // location을 geography로 캐스팅해 실제 지표면 거리(m) 기준으로 반경 검색한다.
    @Query(value = """
            SELECT * FROM spot
            WHERE ST_DWithin(
                location::geography,
                ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography,
                :radiusMeters
            )
            ORDER BY ST_Distance(
                location::geography,
                ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography
            )
            """, nativeQuery = true)
    List<Spot> findNearby(@Param("latitude") double latitude, @Param("longitude") double longitude, @Param("radiusMeters") double radiusMeters);
}

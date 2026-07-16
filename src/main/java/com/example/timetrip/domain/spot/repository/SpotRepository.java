package com.example.timetrip.domain.spot.repository;

import com.example.timetrip.domain.spot.entity.Spot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpotRepository extends JpaRepository<Spot, Long> {

    List<Spot> findAllByOrderByIdAsc();
}

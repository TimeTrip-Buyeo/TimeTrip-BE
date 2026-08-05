package com.example.timetrip.domain.collage.repository;

import com.example.timetrip.domain.collage.entity.Frame;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FrameRepository extends JpaRepository<Frame, Long> {

    List<Frame> findAllByOrderByIdAsc();
}

package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.Story;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StoryRepository extends JpaRepository<Story, Long> {

    List<Story> findBySpotId(Long spotId);
}

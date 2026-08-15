package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.Story;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StoryRepository extends JpaRepository<Story, Long> {

    @Query("select story from Story story join fetch story.spot where story.spot.id = :spotId")
    List<Story> findBySpotIdWithSpot(@Param("spotId") Long spotId);

    @EntityGraph(attributePaths = "spot")
    List<Story> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "spot")
    List<Story> findAllBySpotIdOrderByIdAsc(Long spotId);

    @EntityGraph(attributePaths = "spot")
    List<Story> findAllByStoryTypeOrderByIdAsc(Story.StoryType storyType);

    @EntityGraph(attributePaths = "spot")
    List<Story> findAllBySpotIdAndStoryTypeOrderByIdAsc(Long spotId, Story.StoryType storyType);

    @EntityGraph(attributePaths = "spot")
    Optional<Story> findFirstBySpotIdAndStoryTypeOrderByIdAsc(Long spotId, Story.StoryType storyType);
}

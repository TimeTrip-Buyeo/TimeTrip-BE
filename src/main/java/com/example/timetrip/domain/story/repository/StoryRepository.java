package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.Story;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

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
    List<Story> findAllByStoryTypeAndTopicKoAndStartMonthAndEndMonthOrderByIdAsc(
            Story.StoryType storyType,
            String topicKo,
            Integer startMonth,
            Integer endMonth
    );

    // 스팟별로 개별 조회하는 대신 한 번에 배치 조회하기 위한 메서드.
    // id asc로 정렬해서, 한 스팟에 같은 타입 스토리가 여러 건 있어도 호출측이 결정적으로
    // 가장 먼저 생성된 것을 고를 수 있게 한다.
    @EntityGraph(attributePaths = "spot")
    List<Story> findAllBySpotIdInAndStoryTypeOrderByIdAsc(List<Long> spotIds, Story.StoryType storyType);
}

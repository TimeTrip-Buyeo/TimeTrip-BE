package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AudioFileRepository extends JpaRepository<AudioFile, Long> {

    List<AudioFile> findAllByStoryIdOrderByLanguageAsc(Long storyId);

    Optional<AudioFile> findFirstByStoryIdAndLanguageIgnoreCase(Long storyId, String language);

    List<AudioFile> findAllByStoryIdInAndLanguageIgnoreCase(List<Long> storyIds, String language);

    @Query("""
            select distinct story
            from AudioFile audioFile
            join audioFile.story story
            join fetch story.spot
            where audioFile.spot.id = :spotId
            order by story.id asc
            """)
    List<Story> findStoriesBySpotId(@Param("spotId") Long spotId);

    @Query("""
            select audioFile
            from AudioFile audioFile
            join fetch audioFile.story story
            left join fetch audioFile.spot spot
            where story.id = :storyId
              and (:spotId is null or spot.id = :spotId)
            order by audioFile.language asc, audioFile.id asc
            """)
    List<AudioFile> findAllByStoryIdAndOptionalSpotIdOrderByLanguageAsc(
            @Param("storyId") Long storyId,
            @Param("spotId") Long spotId
    );
}

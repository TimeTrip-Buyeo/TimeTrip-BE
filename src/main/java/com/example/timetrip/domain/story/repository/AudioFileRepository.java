package com.example.timetrip.domain.story.repository;

import com.example.timetrip.domain.story.entity.AudioFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AudioFileRepository extends JpaRepository<AudioFile, Long> {

    List<AudioFile> findAllByStoryIdOrderByLanguageAsc(Long storyId);
}

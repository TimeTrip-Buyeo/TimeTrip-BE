package com.example.timetrip.domain.story.entity;

import com.example.timetrip.domain.spot.entity.Spot;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "AUDIO_FILE")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class AudioFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "story_id", nullable = false)
    private Story story;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spot_id")
    private Spot spot;

    @Column(nullable = false, length = 500)
    private String filePath;

    @Column(nullable = false, length = 5)
    private String language;

    private Integer durationSec;

    @Column(columnDefinition = "TEXT")
    private String script;

    public void updateFile(String filePath, Integer durationSec) {
        this.filePath = filePath;
        this.durationSec = durationSec;
    }
}

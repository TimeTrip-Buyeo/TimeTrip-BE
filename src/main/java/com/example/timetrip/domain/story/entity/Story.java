package com.example.timetrip.domain.story.entity;

import com.example.timetrip.domain.spot.entity.Spot;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "STORY")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Story {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spot_id", nullable = false)
    private Spot spot;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StoryType storyType;

    // SPECIAL 타입에서 이 스토리가 노출되는 달(1~12) 구간. NORMAL은 항상 노출되므로 null.
    private Integer startMonth;
    private Integer endMonth;

    @Column(length = 200)
    private String titleKo;

    @Column(length = 200)
    private String titleEn;

    @Column(length = 200)
    private String titleJa;

    @Column(length = 200)
    private String titleZh;

    @Column(columnDefinition = "TEXT")
    private String contentKo;

    @Column(columnDefinition = "TEXT")
    private String contentEn;

    @Column(columnDefinition = "TEXT")
    private String contentJa;

    @Column(columnDefinition = "TEXT")
    private String contentZh;

    public boolean coversMonth(int month) {
        return storyType == StoryType.NORMAL || (startMonth <= month && month <= endMonth);
    }

    public enum StoryType {
        SPECIAL, NORMAL
    }
}

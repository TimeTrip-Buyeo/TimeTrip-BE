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

    @Column(nullable = false)
    private Integer monthId;

    @Column(length = 200)
    private String titleKo;

    @Column(length = 200)
    private String titleEn;

    @Column(length = 200)
    private String titleJa;

    @Column(length = 200)
    private String titleZh;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private StoryType storyType;

    public enum StoryType {
        special, normal
    }
}

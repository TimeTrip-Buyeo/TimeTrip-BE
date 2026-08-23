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

    // 여러 스팟의 story를 하나로 묶어 도감 주제 목록에서 보여주기 위한 대주제명.
    @Column(length = 200)
    private String topicKo;

    @Column(length = 200)
    private String topicEn;

    @Column(length = 200)
    private String topicJa;

    @Column(length = 200)
    private String topicZh;

    @Column(columnDefinition = "TEXT")
    private String contentKo;

    @Column(columnDefinition = "TEXT")
    private String contentEn;

    @Column(columnDefinition = "TEXT")
    private String contentJa;

    @Column(columnDefinition = "TEXT")
    private String contentZh;

    // 타임슬립 AR 카메라 화면에서 촬영 전 실시간으로 보여주는 반투명 오버레이 이미지(과거 건물)
    @Column(length = 500)
    private String overlayImageUrl;

    // 타임슬립 AR 카메라 화면의 정렬 안내 문구 (예: "과거 건물을 현재 배경에 맞추세요")
    @Column(length = 200)
    private String guideText;

    public boolean coversMonth(int month) {
        return storyType == StoryType.NORMAL || (startMonth <= month && month <= endMonth);
    }

    public void updateKoreanNormalGuide(String titleKo, String contentKo) {
        this.storyType = StoryType.NORMAL;
        this.startMonth = null;
        this.endMonth = null;
        this.titleKo = titleKo;
        this.contentKo = contentKo;
    }

    public enum StoryType {
        SPECIAL, NORMAL
    }
}

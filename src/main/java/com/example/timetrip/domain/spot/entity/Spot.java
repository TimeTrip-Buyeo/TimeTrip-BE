package com.example.timetrip.domain.spot.entity;

import com.example.timetrip.global.common.PatchableString;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SPOT")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Spot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nameKo;

    @Column(length = 100)
    private String nameEn;

    @Column(length = 100)
    private String nameJp;

    @Column(length = 100)
    private String nameZh;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(nullable = false)
    private String address;

    @Column(length = 500)
    private String thumbnailUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SpotType spotType;

    public void update(String nameKo, PatchableString nameEn, PatchableString nameJp, PatchableString nameZh,
                        Double latitude, Double longitude, String address,
                        PatchableString thumbnailUrl, SpotType spotType) {
        if (nameKo != null) this.nameKo = nameKo;
        // PatchableString 필드 자체가 null이면 "생략"(변경 안 함), non-null이면 "명시"(값이 null이어도 반영해 지운다).
        if (nameEn != null) this.nameEn = nameEn.value();
        if (nameJp != null) this.nameJp = nameJp.value();
        if (nameZh != null) this.nameZh = nameZh.value();
        if (latitude != null) this.latitude = latitude;
        if (longitude != null) this.longitude = longitude;
        if (address != null) this.address = address;
        if (thumbnailUrl != null) this.thumbnailUrl = thumbnailUrl.value();
        if (spotType != null) this.spotType = spotType;
    }

    public enum SpotType {
        MAIN, TOUR
    }
}

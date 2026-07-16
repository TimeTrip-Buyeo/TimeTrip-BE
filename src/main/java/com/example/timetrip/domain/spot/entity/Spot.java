package com.example.timetrip.domain.spot.entity;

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

    public void update(String nameKo, String nameEn, String nameJp, String nameZh,
                        Double latitude, Double longitude, String address,
                        String thumbnailUrl, SpotType spotType) {
        if (nameKo != null) this.nameKo = nameKo;
        if (nameEn != null) this.nameEn = nameEn;
        if (nameJp != null) this.nameJp = nameJp;
        if (nameZh != null) this.nameZh = nameZh;
        if (latitude != null) this.latitude = latitude;
        if (longitude != null) this.longitude = longitude;
        if (address != null) this.address = address;
        if (thumbnailUrl != null) this.thumbnailUrl = thumbnailUrl;
        if (spotType != null) this.spotType = spotType;
    }

    public enum SpotType {
        main, tour
    }
}

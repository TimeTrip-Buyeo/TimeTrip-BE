package com.example.timetrip.domain.collage.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "COLLAGE_PHOTO")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class CollagePhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collage_id", nullable = false)
    private Collage collage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "selfie_photo_id", nullable = false)
    private SelfiePhoto selfiePhoto;

    @Column(nullable = false)
    private Byte slotNumber; // 네컷 위치 1~4
}

package com.example.timetrip.domain.collage.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "FRAME")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Frame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collage_id", nullable = false)
    private Collage collage;

    @Column(length = 500)
    private String frameImageUrl;
}

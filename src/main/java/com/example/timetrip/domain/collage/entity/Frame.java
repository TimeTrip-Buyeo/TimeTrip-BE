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

    @Column(length = 100)
    private String name;

    @Column(nullable = false, length = 500)
    private String frameImageUrl;
}

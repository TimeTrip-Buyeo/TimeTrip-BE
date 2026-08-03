package com.example.timetrip.domain.collection.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "COLLECTION_ITEM_POSE")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class CollectionItemPose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collection_item_id", nullable = false)
    private CollectionItem collectionItem;

    @Column(nullable = false, length = 100)
    private String nameKo;

    @Column(length = 100)
    private String nameEn;

    @Column(length = 100)
    private String nameJp;

    @Column(length = 100)
    private String nameZh;

    @Column(nullable = false, length = 500)
    private String poseImageUrl;

    @Column(length = 500)
    private String thumbnailUrl;

    @Column(nullable = false)
    private Integer sortOrder;
}

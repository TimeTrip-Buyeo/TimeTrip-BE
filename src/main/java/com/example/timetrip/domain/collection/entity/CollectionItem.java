package com.example.timetrip.domain.collection.entity;

import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.entity.Story;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "COLLECTION_ITEM")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class CollectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "story_id", nullable = false)
    private Story story;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spot_id", nullable = false)
    private Spot spot;

    @Column(nullable = false, length = 100)
    private String nameKo;

    @Column(length = 100)
    private String nameEn;

    @Column(length = 100)
    private String nameJp;

    @Column(length = 100)
    private String nameZh;

    @Column(length = 200)
    private String shortDescriptionKo;

    @Column(length = 200)
    private String shortDescriptionEn;

    @Column(length = 200)
    private String shortDescriptionJp;

    @Column(length = 200)
    private String shortDescriptionZh;

    @Column(length = 200)
    private String locationKo;

    @Column(length = 200)
    private String locationEn;

    @Column(length = 200)
    private String locationJp;

    @Column(length = 200)
    private String locationZh;

    @Column(length = 200)
    private String periodKo;

    @Column(length = 200)
    private String periodEn;

    @Column(length = 200)
    private String periodJp;

    @Column(length = 200)
    private String periodZh;

    @Column(columnDefinition = "TEXT")
    private String mainFeatureKo;

    @Column(columnDefinition = "TEXT")
    private String mainFeatureEn;

    @Column(columnDefinition = "TEXT")
    private String mainFeatureJp;

    @Column(columnDefinition = "TEXT")
    private String mainFeatureZh;

    @Convert(converter = CollectionItemTypeConverter.class)
    @Column(nullable = false, length = 20)
    private ItemType type;

    @Column(nullable = false)
    private Boolean isCharacter = false;

    @Column(length = 500)
    private String cardImageUrl;

    @Column(length = 500)
    private String detailImageUrl;

    @Column(columnDefinition = "TEXT")
    private String descriptionKo;

    @Column(columnDefinition = "TEXT")
    private String descriptionEn;

    @Column(columnDefinition = "TEXT")
    private String descriptionJp;

    @Column(columnDefinition = "TEXT")
    private String descriptionZh;

    @Column(columnDefinition = "TEXT")
    private String sourceCredit;

    @Column(length = 500)
    private String beforeImageUrl;

    public enum ItemType {
        CHARACTER, ARTIFACT
    }

    @Converter
    public static class CollectionItemTypeConverter implements AttributeConverter<ItemType, String> {

        @Override
        public String convertToDatabaseColumn(ItemType attribute) {
            return attribute == null ? null : attribute.name().toLowerCase();
        }

        @Override
        public ItemType convertToEntityAttribute(String dbData) {
            return dbData == null ? null : ItemType.valueOf(dbData.toUpperCase());
        }
    }
}

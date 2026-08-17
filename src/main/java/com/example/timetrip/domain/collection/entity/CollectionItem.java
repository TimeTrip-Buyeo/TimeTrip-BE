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

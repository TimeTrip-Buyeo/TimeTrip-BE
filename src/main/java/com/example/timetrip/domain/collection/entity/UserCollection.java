package com.example.timetrip.domain.collection.entity;

import com.example.timetrip.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "USER_COLLECTION",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_user_collection_user_item",
                columnNames = {"user_id", "collection_item_id"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class UserCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collection_item_id", nullable = false)
    private CollectionItem collectionItem;

    @Column(nullable = false)
    private LocalDateTime acquiredAt;
}

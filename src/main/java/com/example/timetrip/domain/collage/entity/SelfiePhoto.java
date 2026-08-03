package com.example.timetrip.domain.collage.entity;

import com.example.timetrip.domain.collection.entity.UserCollection;
import com.example.timetrip.domain.collection.entity.CollectionItemPose;
import com.example.timetrip.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "SELFIE_PHOTO")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class SelfiePhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_colloction_id", nullable = false)
    private UserCollection userCollection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collection_item_pose_id")
    private CollectionItemPose collectionItemPose;

    @Column(nullable = false, length = 500)
    private String photoUrl;

    @Column(nullable = false)
    private LocalDateTime takenAt;
}

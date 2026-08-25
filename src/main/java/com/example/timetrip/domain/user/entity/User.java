package com.example.timetrip.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "USERS")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User {

    // 탈퇴 후 이 기간 안에 같은 소셜 계정으로 로그인하면 자동 복구를 허용한다.
    // 기간이 지나면 로그인을 막아 재가입 유예기간 없이 계정이 영구히 살아있는 상태를 방지한다.
    private static final int REACTIVATION_GRACE_PERIOD_DAYS = 30;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nickname;

    @Column(length = 500)
    private String profileImageUrl;

    @Column(nullable = false, length = 5)
    private String language = "ko";

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime lastLoginAt;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Provider provider;

    @Column(length = 100)
    private String providerId;

    private LocalDateTime deletedAt;

    public void updateProfile(String nickname, String profileImageUrl) {
        this.nickname = nickname;
        this.profileImageUrl = profileImageUrl;
    }

    public void updateLastLoginAt() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public void withdraw() {
        this.deletedAt = LocalDateTime.now();
    }

    // 탈퇴 후 같은 소셜 계정으로 다시 로그인하면 재가입 대신 계정을 복구한다.
    public void reactivate() {
        this.deletedAt = null;
    }

    public boolean isWithdrawn() {
        return deletedAt != null;
    }

    public boolean isReactivatable() {
        return deletedAt != null && deletedAt.isAfter(LocalDateTime.now().minusDays(REACTIVATION_GRACE_PERIOD_DAYS));
    }

    public enum Provider {
        KAKAO, GOOGLE, DEV
    }
}

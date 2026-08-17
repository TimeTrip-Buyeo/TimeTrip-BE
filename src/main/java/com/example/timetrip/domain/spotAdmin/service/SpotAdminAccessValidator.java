package com.example.timetrip.domain.spotAdmin.service;

import com.example.timetrip.domain.spotAdmin.exception.SpotAdminErrorCode;
import com.example.timetrip.domain.spotAdmin.exception.SpotAdminException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class SpotAdminAccessValidator {

    private final String adminKey;

    public SpotAdminAccessValidator(
            @Value("${app.admin.api-key:${app.admin.frame-key:}}") String adminKey
    ) {
        this.adminKey = adminKey == null ? "" : adminKey;
    }

    public void validate(String requestedAdminKey) {
        if (adminKey.isBlank() || requestedAdminKey == null) {
            throw new SpotAdminException(SpotAdminErrorCode.SPOT_ADMIN_ACCESS_DENIED);
        }

        boolean matches = MessageDigest.isEqual(
                adminKey.getBytes(StandardCharsets.UTF_8),
                requestedAdminKey.getBytes(StandardCharsets.UTF_8)
        );
        if (!matches) {
            throw new SpotAdminException(SpotAdminErrorCode.SPOT_ADMIN_ACCESS_DENIED);
        }
    }
}

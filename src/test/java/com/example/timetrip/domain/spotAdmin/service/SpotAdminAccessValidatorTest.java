package com.example.timetrip.domain.spotAdmin.service;

import com.example.timetrip.domain.spotAdmin.exception.SpotAdminErrorCode;
import com.example.timetrip.domain.spotAdmin.exception.SpotAdminException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SpotAdminAccessValidatorTest {

    @Test
    void validate_passesWhenAdminKeyMatches() {
        SpotAdminAccessValidator validator = new SpotAdminAccessValidator("secret");

        validator.validate("secret");
    }

    @Test
    void validate_throwsWhenAdminKeyMissing() {
        SpotAdminAccessValidator validator = new SpotAdminAccessValidator("secret");

        assertThatThrownBy(() -> validator.validate(null))
                .isInstanceOf(SpotAdminException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SpotAdminErrorCode.SPOT_ADMIN_ACCESS_DENIED);
    }

    @Test
    void validate_throwsWhenAdminKeyDoesNotMatch() {
        SpotAdminAccessValidator validator = new SpotAdminAccessValidator("secret");

        assertThatThrownBy(() -> validator.validate("wrong"))
                .isInstanceOf(SpotAdminException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SpotAdminErrorCode.SPOT_ADMIN_ACCESS_DENIED);
    }
}

package com.example.timetrip.domain.user.service.command;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class ReviewAccountRegistryTest {

    @Test
    void find_parsesMultipleAccountsFromCommaSeparatedConfig() {
        ReviewAccountRegistry registry = new ReviewAccountRegistry(
                "reviewer:pw1:reviewer@timetrip.local,qa:pw2:qa@timetrip.local");

        Optional<ReviewAccountRegistry.ReviewAccount> reviewer = registry.find("reviewer");
        Optional<ReviewAccountRegistry.ReviewAccount> qa = registry.find("qa");

        assertThat(reviewer).contains(new ReviewAccountRegistry.ReviewAccount("pw1", "reviewer@timetrip.local"));
        assertThat(qa).contains(new ReviewAccountRegistry.ReviewAccount("pw2", "qa@timetrip.local"));
    }

    @Test
    void find_returnsEmptyForUnknownLoginId() {
        ReviewAccountRegistry registry = new ReviewAccountRegistry("reviewer:pw1:reviewer@timetrip.local");

        assertThat(registry.find("unknown")).isEmpty();
    }

    @Test
    void find_returnsEmptyWhenConfigIsBlank() {
        ReviewAccountRegistry registry = new ReviewAccountRegistry("");

        assertThat(registry.find("reviewer")).isEmpty();
    }

    @Test
    void find_ignoresMalformedEntries() {
        ReviewAccountRegistry registry = new ReviewAccountRegistry("broken-entry-without-colons,reviewer:pw1:reviewer@timetrip.local");

        assertThat(registry.find("broken-entry-without-colons")).isEmpty();
        assertThat(registry.find("reviewer")).isPresent();
    }

    @Test
    void find_tolerantOfWhitespaceAroundCommaSeparatedEntries() {
        // 콤마 뒤에 공백을 넣는 실수(운영자가 흔히 하는 포맷)를 해도 정상 파싱되어야 한다.
        ReviewAccountRegistry registry = new ReviewAccountRegistry(
                "reviewer:pw1:reviewer@timetrip.local, qa:pw2:qa@timetrip.local");

        assertThat(registry.find("qa")).contains(new ReviewAccountRegistry.ReviewAccount("pw2", "qa@timetrip.local"));
    }

    @Test
    void find_keepsFirstEntryWhenLoginIdIsDuplicated() {
        ReviewAccountRegistry registry = new ReviewAccountRegistry(
                "reviewer:first-pw:first@timetrip.local,reviewer:second-pw:second@timetrip.local");

        assertThat(registry.find("reviewer"))
                .contains(new ReviewAccountRegistry.ReviewAccount("first-pw", "first@timetrip.local"));
    }
}

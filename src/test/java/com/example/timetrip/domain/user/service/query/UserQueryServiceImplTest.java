package com.example.timetrip.domain.user.service.query;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserQueryServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserQueryServiceImpl userQueryService;

    @Test
    void findById_returnsUserWhenNotWithdrawn() {
        User user = User.builder().id(1L).nickname("홍길동").build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        assertThat(userQueryService.findById(1L)).isEqualTo(user);
    }

    @Test
    void findById_throwsWhenUserWithdrawn() {
        User user = User.builder().id(1L).nickname("홍길동").deletedAt(LocalDateTime.now()).build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        assertThatThrownBy(() -> userQueryService.findById(1L))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.WITHDRAWN_USER);
    }

    @Test
    void findById_throwsWhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userQueryService.findById(1L))
                .isInstanceOf(UserException.class);
    }
}

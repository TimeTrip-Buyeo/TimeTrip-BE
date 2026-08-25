package com.example.timetrip.domain.user.service.query;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.exception.UserErrorCode;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

    // @CurrentUser 리졸버가 매 요청마다 호출하는 인증 진입점.
    // 탈퇴 시 블랙리스트에 오르는 건 탈퇴 요청에 쓰인 accessToken 하나뿐이라,
    // 다른 기기에서 발급받은 아직 만료되지 않은 accessToken으로도 여기서 다시 걸러야 탈퇴 후 접근을 막을 수 있다.
    @Override
    public User findById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException(UserErrorCode.USER_NOT_FOUND));

        if (user.getDeletedAt() != null) {
            throw new AuthException(SecurityErrorCode.WITHDRAWN_USER);
        }

        return user;
    }
}

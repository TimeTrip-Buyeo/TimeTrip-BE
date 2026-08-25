package com.example.timetrip.domain.user.service.query;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.exception.UserErrorCode;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

    @Override
    public User findById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserException(UserErrorCode.USER_NOT_FOUND));
    }
}

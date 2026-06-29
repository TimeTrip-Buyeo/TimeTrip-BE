package com.example.timetrip.domain.user.service.query;

import com.example.timetrip.domain.user.entity.User;

public interface UserQueryService {

    User findById(Long userId);
}

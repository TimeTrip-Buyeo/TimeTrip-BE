package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;

public interface UserCommandService {

    User saveOrUpdate(OAuth2UserInfo userInfo, User.Provider provider);
}

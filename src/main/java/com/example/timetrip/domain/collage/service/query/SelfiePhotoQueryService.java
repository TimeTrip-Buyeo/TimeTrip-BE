package com.example.timetrip.domain.collage.service.query;

import com.example.timetrip.domain.user.entity.User;
import org.springframework.core.io.Resource;

public interface SelfiePhotoQueryService {

    Resource getFile(User user, Long selfiePhotoId);
}

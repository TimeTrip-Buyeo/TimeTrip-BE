package com.example.timetrip.domain.collage.service.query;

import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import org.springframework.core.io.Resource;

public interface CollageQueryService {

    CollageResponseDTO.SelfiePhotoOptionListResponse getSelfiePhotoOptions(
            User user,
            Long collectionItemId,
            Long spotId,
            String language
    );

    CollageResponseDTO.CollageListResponse getCollages(User user);

    CollageResponseDTO.CollageDetailResponse getCollageDetail(User user, Long collageId);

    CollageResponseDTO.FrameListResponse getFrames();

    Resource getFile(User user, Long collageId);
}

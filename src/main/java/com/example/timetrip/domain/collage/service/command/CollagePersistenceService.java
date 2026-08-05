package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.CollagePhoto;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collage.repository.CollagePhotoRepository;
import com.example.timetrip.domain.collage.repository.CollageRepository;
import com.example.timetrip.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
class CollagePersistenceService {

    private final CollageRepository collageRepository;
    private final CollagePhotoRepository collagePhotoRepository;

    @Transactional
    Collage save(User user, Frame frame, String resultImageUrl, List<SelfiePhoto> orderedSelfiePhotos) {
        Collage collage = collageRepository.saveAndFlush(Collage.builder()
                .user(user)
                .frame(frame)
                .frameImageUrl(frame == null ? null : frame.getFrameImageUrl())
                .resultImageUrl(resultImageUrl)
                .createdAt(LocalDateTime.now())
                .build());

        for (int i = 0; i < orderedSelfiePhotos.size(); i++) {
            collagePhotoRepository.save(CollagePhoto.builder()
                    .collage(collage)
                    .selfiePhoto(orderedSelfiePhotos.get(i))
                    .slotNumber((byte) (i + 1))
                    .build());
        }

        return collage;
    }
}

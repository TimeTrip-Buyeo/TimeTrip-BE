package com.example.timetrip.domain.collage.converter;

import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.collage.entity.Collage;
import com.example.timetrip.domain.collage.entity.CollagePhoto;
import com.example.timetrip.domain.collage.entity.Frame;
import com.example.timetrip.domain.collage.entity.SelfiePhoto;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.spot.entity.Spot;

import java.util.List;

import static com.example.timetrip.global.util.MediaUrlUtils.encodeHttpUrl;

public class CollageConverter {

    public static CollageResponseDTO.SelfiePhotoOptionListResponse toSelfiePhotoOptionListResponse(
            List<SelfiePhoto> selfiePhotos,
            String language
    ) {
        List<CollageResponseDTO.SelfiePhotoOptionResponse> options = selfiePhotos.stream()
                .map(selfiePhoto -> toSelfiePhotoOptionResponse(selfiePhoto, language))
                .toList();

        return new CollageResponseDTO.SelfiePhotoOptionListResponse(options);
    }

    public static CollageResponseDTO.SelfiePhotoOptionResponse toSelfiePhotoOptionResponse(
            SelfiePhoto selfiePhoto,
            String language
    ) {
        CollectionItem collectionItem = selfiePhoto.getUserCollection().getCollectionItem();
        Spot spot = collectionItem.getSpot();

        return new CollageResponseDTO.SelfiePhotoOptionResponse(
                selfiePhoto.getId(),
                toSelfiePhotoUrl(selfiePhoto),
                collectionItem.getId(),
                CollectionResponseDTO.resolveName(collectionItem, language),
                spot.getId(),
                resolveSpotName(spot, language),
                selfiePhoto.getTakenAt()
        );
    }

    public static CollageResponseDTO.CollageCreateResponse toCollageCreateResponse(Collage collage) {
        return new CollageResponseDTO.CollageCreateResponse(
                collage.getId(),
                toCollageImageUrl(collage),
                toFrameId(collage),
                encodeHttpUrl(collage.getFrameImageUrl()),
                collage.getCreatedAt(),
                true
        );
    }

    public static CollageResponseDTO.CollageListResponse toCollageListResponse(List<Collage> collages) {
        List<CollageResponseDTO.CollageSummaryResponse> summaries = collages.stream()
                .map(CollageConverter::toCollageSummaryResponse)
                .toList();

        return new CollageResponseDTO.CollageListResponse(summaries);
    }

    public static CollageResponseDTO.CollageSummaryResponse toCollageSummaryResponse(Collage collage) {
        return new CollageResponseDTO.CollageSummaryResponse(
                collage.getId(),
                toCollageImageUrl(collage),
                collage.getCreatedAt()
        );
    }

    public static CollageResponseDTO.CollageDetailResponse toCollageDetailResponse(
            Collage collage,
            List<CollagePhoto> collagePhotos
    ) {
        List<CollageResponseDTO.CollagePhotoResponse> photos = collagePhotos.stream()
                .map(CollageConverter::toCollagePhotoResponse)
                .toList();

        return new CollageResponseDTO.CollageDetailResponse(
                collage.getId(),
                toCollageImageUrl(collage),
                toFrameId(collage),
                encodeHttpUrl(collage.getFrameImageUrl()),
                photos,
                collage.getCreatedAt(),
                true
        );
    }

    public static CollageResponseDTO.FrameListResponse toFrameListResponse(List<Frame> frames) {
        List<CollageResponseDTO.FrameResponse> responses = frames.stream()
                .map(CollageConverter::toFrameResponse)
                .toList();

        return new CollageResponseDTO.FrameListResponse(responses);
    }

    public static CollageResponseDTO.FrameResponse toFrameResponse(Frame frame) {
        return new CollageResponseDTO.FrameResponse(
                frame.getId(),
                frame.getName(),
                encodeHttpUrl(frame.getFrameImageUrl())
        );
    }

    private static Long toFrameId(Collage collage) {
        return collage.getFrame() == null ? null : collage.getFrame().getId();
    }

    public static CollageResponseDTO.CollagePhotoResponse toCollagePhotoResponse(CollagePhoto collagePhoto) {
        return new CollageResponseDTO.CollagePhotoResponse(
                collagePhoto.getSelfiePhoto().getId(),
                toSelfiePhotoUrl(collagePhoto.getSelfiePhoto()),
                collagePhoto.getSlotNumber().intValue()
        );
    }

    public static String toSelfiePhotoUrl(SelfiePhoto selfiePhoto) {
        return "/api/selfie-photos/" + selfiePhoto.getId() + "/file";
    }

    public static String toCollageImageUrl(Collage collage) {
        return "/api/collages/" + collage.getId() + "/file";
    }

    private static String resolveSpotName(Spot spot, String language) {
        return switch (language) {
            case "en" -> fallback(spot.getNameEn(), spot.getNameKo());
            case "ja" -> fallback(spot.getNameJp(), spot.getNameKo());
            case "zh" -> fallback(spot.getNameZh(), spot.getNameKo());
            default -> spot.getNameKo();
        };
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}

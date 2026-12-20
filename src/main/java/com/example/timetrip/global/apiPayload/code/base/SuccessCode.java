package com.example.timetrip.global.apiPayload.code.base;

import com.example.timetrip.global.apiPayload.code.BaseCode;
import com.example.timetrip.global.apiPayload.code.ReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum SuccessCode implements BaseCode {
    _OK(HttpStatus.OK, "COMMON200", "성공입니다."),
    _CREATED(HttpStatus.CREATED, "COMMON201", "생성했습니다."),
    _NO_CONTENT(HttpStatus.NO_CONTENT, "COMMON204", "삭제했습니다."),
    COLLECTION_ITEMS_OK(HttpStatus.OK, "COLLECTION_200", "도감별 목록 조회 성공"),
    COLLECTION_ITEM_POSES_OK(HttpStatus.OK, "COLLECTION2001", "컬렉션 아이템 포즈 목록 조회 성공"),
    STORY_TOPICS_OK(HttpStatus.OK, "COLLECTION2002", "도감 주제 목록 조회 성공"),
    COLLECTION_ITEM_DETAIL_OK(HttpStatus.OK, "COLLECTION2003", "도감 아이템 상세 조회 성공"),
    COLLECTION_ITEM_ACQUIRED(HttpStatus.OK, "COLLECTION2004", "도감 아이템을 획득했습니다."),
    SELFIE_PHOTO_SAVED(HttpStatus.OK, "SELFIE2001", "셀카 사진이 저장되었습니다."),
    SELFIE_PHOTO_DELETED(HttpStatus.OK, "SELFIE2002", "셀카 사진이 삭제되었습니다."),
    ALBUMS_OK(HttpStatus.OK, "ALBUM_2001", "앨범 목록 조회 성공"),
    ALBUM_PHOTOS_OK(HttpStatus.OK, "ALBUM_2002", "앨범 사진 조회 성공"),
    ALBUM_PHOTO_DETAIL_OK(HttpStatus.OK, "PHOTO_200", "셀카 사진 조회 성공"),
    COLLAGE_SELFIE_PHOTOS_OK(HttpStatus.OK, "COLLAGE2001", "콜라주용 셀카 사진 목록 조회 성공"),
    COLLAGE_CREATED(HttpStatus.OK, "COLLAGE2002", "콜라주가 생성되었습니다."),
    COLLAGES_OK(HttpStatus.OK, "COLLAGE2003", "콜라주 목록 조회 성공"),
    COLLAGE_DETAIL_OK(HttpStatus.OK, "COLLAGE2004", "콜라주 상세 조회 성공"),
    COLLAGE_FRAMES_OK(HttpStatus.OK, "COLLAGE2005", "프레임 목록 조회 성공"),
    FRAME_CREATED(HttpStatus.CREATED, "COLLAGE2006", "프레임이 등록되었습니다."),
    TIMESLIP_OVERLAY_OK(HttpStatus.OK, "TIMESLIP2001", "타임슬립 오버레이 조회 성공"),
    TIMESLIP_PHOTO_SAVED(HttpStatus.OK, "TIMESLIP2002", "타임슬립 사진이 저장되었습니다."),
    SPOT_STORY_OK(HttpStatus.OK, "STORY2001", "스팟 스토리 조회 성공"),
    AUDIO_GUIDE_OK(HttpStatus.OK, "AUDIO2001", "오디오가이드 조회 성공"),
    NORMAL_STORY_SYNC_OK(HttpStatus.OK, "STORY2002", "NORMAL 스토리 동기화 완료"),
    ;

    private final HttpStatus httpStatus;

    private final String code;
    private final String message;

    @Override
    public ReasonDTO getReasonHttpStatus() {
        return ReasonDTO.builder()
                .httpStatus(this.httpStatus)
                .isSuccess(true)
                .code(this.code)
                .message(this.message)
                .build();
    }
}

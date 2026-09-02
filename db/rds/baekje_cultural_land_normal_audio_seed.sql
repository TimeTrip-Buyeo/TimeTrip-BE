-- Add DB/S3 fallback audio for Baekje Cultural Land.
--
-- Why this exists:
-- - Odii returns Baekje Cultural Land scripts, but audioUrl is empty.
-- - The app needs a playable basic audio guide for TOUR spotId 11.
--
-- Before running this SQL on production, upload the generated mp3 to:
-- s3://timetrip-152500409350-ap-northeast-2-an/audio-guides/normal/normal_일반가이드_백제문화단지_all_ko.mp3

BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

DO $$
DECLARE
    v_story_id bigint;
    v_script text := '살아나는 백제, 백제문화단지

여러분이 지금 보시는 이곳은 백제의 역사와 문화를 한눈에 볼 수 있는 백제문화단지예요.
첨단 기술을 활용해 백제시대의 다양한 모습을 생생하게 재현한 곳이죠.
그럼 지금부터 저와 함께 백제문화단지에 대해 알아볼까요?

여러분은 백제에 대해서 얼마나 알고 계세요?
삼국시대 한반도의 강국으로 군림했던 백제는 오랜 역사와 뛰어난 문화를 가지고 있었지만,
당시를 알 수 있는 것들이 많이 남아있지 않아서 사람들의 관심을 받지 못했어요.
그래서 찬란했던 백제시대의 역사와 문화를 전 세계에 알리고자
백제의 마지막 수도였던 부여에 백제문화단지를 조성하게 됐죠.

백제문화단지에는 역사서에 적혀있지만, 오랜 시간이 흘러 그 모습을 알 수 없던
백제의 다양한 문화유산이 한자리에 모여 있답니다.
대표적으로 백제 건국 당시의 도성인 위례성과 백제시대를 대표하는 고분들이 재현되어 있어요.
그리고 10여 년의 긴 시간 동안 충분한 고증을 거쳐 조성된 백제 최고의 궁성인 사비궁과
사비시대 왕족들이 나라의 안녕을 위해 기도 드렸던 능사도 보실 수 있죠.
마지막으로 국내 최초의 백제 역사 전문 박물관인 백제역사문화관도 관람하실 수 있으니
놓치지 말고 꼭 살펴보세요.

지금까지 제가 백제문화단지에 대해 간단하게 설명 드렸지만,
이곳에는 제가 말씀드린 것보다 더 많은 볼거리들이 가득하답니다.
그럼 지금부터 당시의 모습을 살펴보고,
체험하며 백제시대를 만끽하는 시간이 되시길 바래요.';
BEGIN
    SELECT id
    INTO v_story_id
    FROM story
    WHERE spot_id = 11
      AND story_type = 'NORMAL'
    ORDER BY id
    LIMIT 1;

    IF v_story_id IS NULL THEN
        INSERT INTO story (
            spot_id,
            story_type,
            start_month,
            end_month,
            title_ko,
            title_en,
            title_ja,
            title_zh,
            content_ko,
            content_en,
            content_ja,
            content_zh
        )
        VALUES (
            11,
            'NORMAL',
            NULL,
            NULL,
            '백제문화단지 일반 가이드',
            'Baekje Cultural Land General Guide',
            '百済文化団地 一般ガイド',
            '百济文化园一般导览',
            v_script,
            NULL,
            NULL,
            NULL
        )
        RETURNING id INTO v_story_id;
    ELSE
        UPDATE story
        SET
            story_type = 'NORMAL',
            start_month = NULL,
            end_month = NULL,
            title_ko = '백제문화단지 일반 가이드',
            title_en = COALESCE(title_en, 'Baekje Cultural Land General Guide'),
            title_ja = COALESCE(title_ja, '百済文化団地 一般ガイド'),
            title_zh = COALESCE(title_zh, '百济文化园一般导览'),
            content_ko = v_script
        WHERE id = v_story_id;
    END IF;

    DELETE FROM audio_file
    WHERE story_id = v_story_id
      AND lower(language) = 'ko';

    INSERT INTO audio_file (
        story_id,
        language,
        file_path,
        duration_sec,
        script
    )
    VALUES (
        v_story_id,
        'ko',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B0%B1%EC%A0%9C%EB%AC%B8%ED%99%94%EB%8B%A8%EC%A7%80_all_ko.mp3',
        122,
        v_script
    );
END $$;

COMMIT;

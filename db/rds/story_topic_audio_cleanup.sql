-- TimeTrip story/audio_file model cleanup.
--
-- Goal
-- - story: keep only guide/collection topics.
-- - audio_file: keep language-specific audio file rows, plus the original spot and script.
-- - collection_item: point to the topic story instead of a per-spot script story.
--
-- IMPORTANT
-- This is a data-model transition SQL. Do not run it on production until the APIs
-- that currently query Story by spot_id are ready to read guide details from audio_file.
-- In the current code, GET /api/spots/{spotId}/story still depends on story.spot_id.

BEGIN;

-- 1. Extend audio_file so individual guide files can carry the spot/script detail
-- that used to live on each duplicated story row.
ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS spot_id bigint,
    ADD COLUMN IF NOT EXISTS script text;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'fk_audio_file_spot'
    ) THEN
        ALTER TABLE audio_file
            ADD CONSTRAINT fk_audio_file_spot
            FOREIGN KEY (spot_id) REFERENCES spot(id);
    END IF;
END $$;

CREATE INDEX IF NOT EXISTS idx_audio_file_story_spot_language
    ON audio_file (story_id, spot_id, language);

-- 2. Preserve the current script and original spot on each audio file row before
-- merging duplicated story rows.
UPDATE audio_file af
SET
    spot_id = s.spot_id,
    script = CASE lower(af.language)
        WHEN 'ko' THEN s.content_ko
        WHEN 'en' THEN s.content_en
        WHEN 'ja' THEN s.content_ja
        WHEN 'zh' THEN s.content_zh
        ELSE s.content_ko
    END
FROM story s
WHERE af.story_id = s.id;

-- 3. Map per-spot story rows to their topic representative story rows.
CREATE TEMP TABLE story_topic_map (
    old_story_id bigint PRIMARY KEY,
    topic_story_id bigint NOT NULL
) ON COMMIT DROP;

INSERT INTO story_topic_map (old_story_id, topic_story_id) VALUES
    -- NORMAL guides stay as-is.
    (1, 1), (2, 2), (3, 3),

    -- 1~2월 왕실의례, 사찰 창건
    (4, 4), (5, 4), (6, 4), (7, 4), (8, 4),

    -- 3~4월 사비천도와 왕도의 시작
    (9, 9), (10, 9), (11, 9), (12, 9), (13, 9),

    -- 5~6월 백제 문화 전성기
    (14, 14), (15, 14), (16, 14), (17, 14), (18, 14),

    -- 7월 황산벌 전투와 최후의 방어
    (19, 19), (20, 19), (21, 19), (22, 19), (23, 19),

    -- 8~9월 사비 함락과 백제 멸망
    (24, 24), (25, 24), (26, 24), (27, 24), (28, 24),

    -- 10~12월 부흥운동과 유민의 시대
    (29, 29), (30, 29), (31, 29), (32, 29), (33, 29);

-- 4. Move audio/timeslip references to the topic story rows.
UPDATE audio_file af
SET story_id = m.topic_story_id
FROM story_topic_map m
WHERE af.story_id = m.old_story_id;

UPDATE timeslip_photo tp
SET story_id = m.topic_story_id
FROM story_topic_map m
WHERE tp.story_id = m.old_story_id;

-- 5. Fix collection item -> story topic mapping based on the final content table.
-- This intentionally uses collection_item.id instead of the previous story_id,
-- because some production/test rows were already attached to wrong or NORMAL stories.
CREATE TEMP TABLE collection_item_topic_map (
    collection_item_id bigint PRIMARY KEY,
    topic_story_id bigint NOT NULL
) ON COMMIT DROP;

INSERT INTO collection_item_topic_map (collection_item_id, topic_story_id) VALUES
    -- 1~2월 왕실의례, 사찰 창건
    (1, 4),   -- 법왕
    (3, 4),   -- 성왕
    (12, 4),  -- 천문대비석
    (27, 4),  -- 궁남지 출토 목간
    (28, 4),  -- 무량사 불상

    -- 3~4월 사비천도와 왕도의 시작
    (2, 9),   -- 무왕
    (14, 9),  -- 구드래 일원 유적 출토 초석
    (17, 9),  -- 석조여래좌상
    (18, 9),  -- 목간
    (31, 9),  -- 나성 성벽

    -- 5~6월 백제 문화 전성기
    (6, 14),  -- 선화공주
    (7, 14),  -- 승려 도림
    (16, 14), -- 칠지도 모형
    (25, 14), -- 금동대향로
    (30, 14), -- 고란초

    -- 7월 황산벌 전투와 최후의 방어
    (4, 19),  -- 의자왕
    (5, 19),  -- 계백장군
    (11, 19), -- 쇠화살촉
    (19, 19), -- 토제기대
    (24, 19), -- 금동관음보살입상/금동불상

    -- 8~9월 사비 함락과 백제 멸망
    (8, 24),  -- 백제 백성
    (9, 24),  -- 삼천궁녀
    (13, 24), -- 장란형토기
    (15, 24), -- 평제비문
    (29, 24), -- 스이키계 토기편

    -- 10~12월 부흥운동과 유민의 시대
    (10, 29), -- 복신
    (20, 29), -- 비녀
    (21, 29), -- 연화문기와
    (22, 29), -- 무량사 오층석탑
    (23, 29), -- 능산리사지 석조사리감
    (26, 29); -- 정림사지 오층석탑

UPDATE collection_item ci
SET story_id = m.topic_story_id
FROM collection_item_topic_map m
WHERE ci.id = m.collection_item_id;

-- Item 26 currently exists in seed data but is not present in the latest source table
-- as a distinct collection item because 정림사지 석탑 was replaced by 석조여래좌상.
-- It is still remapped to the 10~12월 topic here so duplicate story cleanup does
-- not violate the collection_item.story_id foreign key. Delete or hide it only
-- after product confirmation.

-- 6. story is now topic metadata only, so remove script content from retained topic rows.
UPDATE story
SET
    content_ko = NULL,
    content_en = NULL,
    content_ja = NULL,
    content_zh = NULL
WHERE id IN (1, 2, 3, 4, 9, 14, 19, 24, 29);

-- 7. Delete duplicated per-spot script story rows after all references moved.
DELETE FROM story
WHERE id NOT IN (1, 2, 3, 4, 9, 14, 19, 24, 29);

SELECT setval('story_id_seq', (SELECT max(id) FROM story), true);

-- 8. Verification result sets.
-- Should return 9 story rows: 3 NORMAL + 6 SPECIAL topics.
SELECT id, story_type, start_month, end_month, title_ko, spot_id
FROM story
ORDER BY id;

-- Should return 0 rows after collection items are remapped away from NORMAL stories.
SELECT ci.id AS collection_item_id, ci.name_ko, ci.story_id, s.story_type, s.title_ko
FROM collection_item ci
JOIN story s ON s.id = ci.story_id
WHERE s.story_type = 'NORMAL'
ORDER BY ci.id;

-- Shows topic-level collection counts.
SELECT s.id AS story_id, s.title_ko, count(ci.id) AS collection_item_count
FROM story s
LEFT JOIN collection_item ci ON ci.story_id = s.id
GROUP BY s.id, s.title_ko
ORDER BY s.id;

-- Shows guide audio rows by topic/original spot/language.
SELECT story_id, spot_id, language, count(*) AS audio_count
FROM audio_file
GROUP BY story_id, spot_id, language
ORDER BY story_id, spot_id, language;

COMMIT;

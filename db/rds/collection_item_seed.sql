-- TimeTrip final collection item seed generated from the provided character/artifact image folders.
-- Source: /Users/munchaerin/Downloads/drive-download-20260816T155906Z-1-001
--
-- IMPORTANT
-- 1. This is final collection item seed data from the provided files only.
-- 2. Existing collection item test data is removed before inserting this seed.
-- 3. TRUNCATE collection_item CASCADE also removes dependent rows such as collection_item_pose, user_collection, selfie_photo, collage related rows, etc.
-- 4. The folders contain image files only. Image URLs use TODO_IMAGE_URL placeholders; replace them with real S3/CDN URLs after uploading assets.
-- 5. Character files named with numbers (for example 법왕1.png, 법왕2.png, 법왕3.png) are selfie frame/pose images and are inserted into collection_item_pose.
-- 6. This seed assumes db/rds/story_audio_seed.sql has already inserted story IDs 1..33.

BEGIN;

-- Remove old/test collection data, then rebuild from final image data.
TRUNCATE TABLE collection_item RESTART IDENTITY CASCADE;

INSERT INTO collection_item (id, story_id, spot_id, name_ko, name_en, name_jp, name_zh, type, is_character, card_image_url, detail_image_url, before_image_url, description_ko, description_en, description_jp, description_zh) VALUES
(1, 5, 3, '법왕', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕1.png', 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕1.png', 'TODO_IMAGE_URL/collection-items/beopwang/before/법왕_실루엣.png', NULL, NULL, NULL, NULL),
(2, 4, 1, '무왕', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕1.png', 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕1.png', 'TODO_IMAGE_URL/collection-items/muwang/before/무왕_실루엣.png', NULL, NULL, NULL, NULL),
(3, 9, 1, '성왕', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕1.png', 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕1.png', 'TODO_IMAGE_URL/collection-items/seongwang/before/성왕_실루엣.png', NULL, NULL, NULL, NULL),
(4, 24, 1, '의자왕', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕1.png', 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕1.png', 'TODO_IMAGE_URL/collection-items/uijawang/before/의자왕_실루엣.png', NULL, NULL, NULL, NULL),
(5, 19, 1, '계백장군', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군1.png', 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군1.png', 'TODO_IMAGE_URL/collection-items/gyebaek/before/계백장군_실루엣.png', NULL, NULL, NULL, NULL),
(6, 3, 10, '선화공주', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주1.png', 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주1.png', 'TODO_IMAGE_URL/collection-items/seonhwa/before/선화공주_실루엣.png', NULL, NULL, NULL, NULL),
(7, 19, 1, '승려 도림', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림1.png', 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림1.png', 'TODO_IMAGE_URL/collection-items/dorim/before/승려_도림_실루엣.png', NULL, NULL, NULL, NULL),
(8, 24, 1, '백제 백성', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성1.png', 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성1.png', 'TODO_IMAGE_URL/collection-items/baekje-people/before/백제_백성_실루엣.png', NULL, NULL, NULL, NULL),
(9, 25, 2, '삼천궁녀', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀1.png', 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀1.png', 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/before/삼천궁녀_실루엣.png', NULL, NULL, NULL, NULL),
(10, 29, 2, '복신', NULL, NULL, NULL, 'character', true, 'TODO_IMAGE_URL/collection-items/boksin/frames/복신1.png', 'TODO_IMAGE_URL/collection-items/boksin/frames/복신1.png', 'TODO_IMAGE_URL/collection-items/boksin/before/복신_실루엣.png', NULL, NULL, NULL, NULL),
(11, 19, 1, '쇠화살촉', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/iron-arrowhead/card/국중박-쇠화살촉.jpg', 'TODO_IMAGE_URL/collection-items/iron-arrowhead/card/국중박-쇠화살촉.jpg', 'TODO_IMAGE_URL/collection-items/iron-arrowhead/before/국중박-쇠화살촉_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(12, 7, 7, '천문대비석', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/cheonmundae-stele/card/한국민족문화대백과사전_천문대비석.jpg', 'TODO_IMAGE_URL/collection-items/cheonmundae-stele/card/한국민족문화대백과사전_천문대비석.jpg', 'TODO_IMAGE_URL/collection-items/cheonmundae-stele/before/한국민족문화대백과사전_천문대비석_실루엣_9B9B9B.png', NULL, NULL, NULL, NULL),
(13, 2, 9, '장란형토기', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/jangran-pottery/card/국부박-장란형토기.jpg', 'TODO_IMAGE_URL/collection-items/jangran-pottery/card/국부박-장란형토기.jpg', 'TODO_IMAGE_URL/collection-items/jangran-pottery/before/국부박-장란형토기_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(14, 13, 13, '구드래 일원 유적 출토 초석', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/gudeurae-foundation-stone/card/국가유산포털_구드래일원유적출토초석.jpg', 'TODO_IMAGE_URL/collection-items/gudeurae-foundation-stone/card/국가유산포털_구드래일원유적출토초석.jpg', 'TODO_IMAGE_URL/collection-items/gudeurae-foundation-stone/before/구드래일원유적출토초석_실루엣_9B9B9B.png', NULL, NULL, NULL, NULL),
(15, 30, 3, '평제비문', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/pyeongje-inscription/card/국중박-평제비문.jpg', 'TODO_IMAGE_URL/collection-items/pyeongje-inscription/card/국중박-평제비문.jpg', 'TODO_IMAGE_URL/collection-items/pyeongje-inscription/before/국중박-평제비문_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(16, 2, 9, '칠지도 모형', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/seven-branched-sword-model/card/국중박_칠지도모형.jpg', 'TODO_IMAGE_URL/collection-items/seven-branched-sword-model/card/국중박_칠지도모형.jpg', 'TODO_IMAGE_URL/collection-items/seven-branched-sword-model/before/국중박_칠지도모형_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(17, 27, 12, '석조여래좌상', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/stone-seated-buddha/card/국가유산포털_석조여래좌상.jpg', 'TODO_IMAGE_URL/collection-items/stone-seated-buddha/card/국가유산포털_석조여래좌상.jpg', 'TODO_IMAGE_URL/collection-items/stone-seated-buddha/before/국가유산포털_석조여래좌상_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(18, 9, 1, '목간', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/wooden-tablet/card/국립문화유산연구원_목간.png', 'TODO_IMAGE_URL/collection-items/wooden-tablet/card/국립문화유산연구원_목간.png', 'TODO_IMAGE_URL/collection-items/wooden-tablet/before/국립문화유산연구원_목간_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(19, 2, 9, '토제기대', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/pottery-stand/card/국부관-토제기대(제기).jpg', 'TODO_IMAGE_URL/collection-items/pottery-stand/card/국부관-토제기대(제기).jpg', 'TODO_IMAGE_URL/collection-items/pottery-stand/before/국부관-토제기대_제기__silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(20, 15, 4, '비녀', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/hairpin/card/국부관-비녀.jpg', 'TODO_IMAGE_URL/collection-items/hairpin/card/국부관-비녀.jpg', 'TODO_IMAGE_URL/collection-items/hairpin/before/국부관-비녀_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(21, 10, 3, '연화문기와', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/lotus-roof-tile/card/국중박-연화문기와.jpg', 'TODO_IMAGE_URL/collection-items/lotus-roof-tile/card/국중박-연화문기와.jpg', 'TODO_IMAGE_URL/collection-items/lotus-roof-tile/before/국중박-연화문기와_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(22, 32, 8, '무량사 오층석탑', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/muryangsa-five-story-pagoda/card/국중박-무량사오층석탑.jpg', 'TODO_IMAGE_URL/collection-items/muryangsa-five-story-pagoda/card/국중박-무량사오층석탑.jpg', 'TODO_IMAGE_URL/collection-items/muryangsa-five-story-pagoda/before/국중박-무량사오층석탑_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(23, 15, 4, '능산리사지 석조사리감', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/neungsanri-stone-reliquary/card/국부관-능산리사지 석조사리감.jpg', 'TODO_IMAGE_URL/collection-items/neungsanri-stone-reliquary/card/국부관-능산리사지 석조사리감.jpg', 'TODO_IMAGE_URL/collection-items/neungsanri-stone-reliquary/before/국부관-능산리사지_석조사리감_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(24, 10, 3, '금동불상', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/gilt-bronze-buddha/card/국중박-금동불상.jpg', 'TODO_IMAGE_URL/collection-items/gilt-bronze-buddha/card/국중박-금동불상.jpg', 'TODO_IMAGE_URL/collection-items/gilt-bronze-buddha/before/국중박-금동불상_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(25, 15, 4, '금동대향로', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/gilt-bronze-incense-burner/card/국립문화유산연구원_금동대향로.jpg', 'TODO_IMAGE_URL/collection-items/gilt-bronze-incense-burner/card/국립문화유산연구원_금동대향로.jpg', 'TODO_IMAGE_URL/collection-items/gilt-bronze-incense-burner/before/국립문화유산연구원_금동대향로_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(26, 30, 3, '정림사지 오층석탑', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/jeongnimsaji-five-story-pagoda/card/국립문화유산연구원_정림사지오층석탁.jpg', 'TODO_IMAGE_URL/collection-items/jeongnimsaji-five-story-pagoda/card/국립문화유산연구원_정림사지오층석탁.jpg', 'TODO_IMAGE_URL/collection-items/jeongnimsaji-five-story-pagoda/before/국립문화유산연구원_정림사지오층석탑_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(27, 16, 6, '궁남지 출토 목간', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/gungnamji-wooden-tablet/card/국립문화유산연구원_부여궁남지출토목간.jpg', 'TODO_IMAGE_URL/collection-items/gungnamji-wooden-tablet/card/국립문화유산연구원_부여궁남지출토목간.jpg', 'TODO_IMAGE_URL/collection-items/gungnamji-wooden-tablet/before/국립문화유산연구원_부여궁남지출토목간_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(28, 32, 8, '무량사 불상', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/muryangsa-buddha/card/국립문화유산연구원_무량사불상.jpg', 'TODO_IMAGE_URL/collection-items/muryangsa-buddha/card/국립문화유산연구원_무량사불상.jpg', 'TODO_IMAGE_URL/collection-items/muryangsa-buddha/before/국립문화유산연구원_무량사불상_실루엣(배경제거)_9B9B9B.png', NULL, NULL, NULL, NULL),
(29, 2, 9, '스이키계 토기편', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/sueki-pottery-sherd/card/국부관-스이키계토기편.jpg', 'TODO_IMAGE_URL/collection-items/sueki-pottery-sherd/card/국부관-스이키계토기편.jpg', 'TODO_IMAGE_URL/collection-items/sueki-pottery-sherd/before/국부관-스이키계토기편_silhouette(배경제거).png', NULL, NULL, NULL, NULL),
(30, 27, 12, '고란초', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/gorancho/card/지피티_고란초2.png', 'TODO_IMAGE_URL/collection-items/gorancho/card/지피티_고란초2.png', 'TODO_IMAGE_URL/collection-items/gorancho/before/지피티_고란초_실루엣_9B9B9B.png', NULL, NULL, NULL, NULL),
(31, 11, 5, '나성 성벽', NULL, NULL, NULL, 'artifact', false, 'TODO_IMAGE_URL/collection-items/naseong-wall/card/나성성벽.png', 'TODO_IMAGE_URL/collection-items/naseong-wall/card/나성성벽.png', 'TODO_IMAGE_URL/collection-items/naseong-wall/before/나성성벽_실루엣_9B9B9B.png', NULL, NULL, NULL, NULL);

INSERT INTO collection_item_pose (id, collection_item_id, name_ko, name_en, name_jp, name_zh, pose_image_url, thumbnail_url, sort_order) VALUES
(1, 1, '법왕 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕1.png', 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕1.png', 1),
(2, 1, '법왕 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕2.png', 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕2.png', 2),
(3, 1, '법왕 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕3.png', 'TODO_IMAGE_URL/collection-items/beopwang/frames/법왕3.png', 3),
(4, 2, '무왕 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕1.png', 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕1.png', 1),
(5, 2, '무왕 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕2.png', 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕2.png', 2),
(6, 2, '무왕 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕3.png', 'TODO_IMAGE_URL/collection-items/muwang/frames/무왕3.png', 3),
(7, 3, '성왕 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕1.png', 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕1.png', 1),
(8, 3, '성왕 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕2.png', 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕2.png', 2),
(9, 3, '성왕 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕3.png', 'TODO_IMAGE_URL/collection-items/seongwang/frames/성왕3.png', 3),
(10, 4, '의자왕 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕1.png', 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕1.png', 1),
(11, 4, '의자왕 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕2.png', 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕2.png', 2),
(12, 4, '의자왕 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕3.png', 'TODO_IMAGE_URL/collection-items/uijawang/frames/의자왕3.png', 3),
(13, 5, '계백장군 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군1.png', 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군1.png', 1),
(14, 5, '계백장군 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군2.png', 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군2.png', 2),
(15, 5, '계백장군 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군3.png', 'TODO_IMAGE_URL/collection-items/gyebaek/frames/계백장군3.png', 3),
(16, 6, '선화공주 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주1.png', 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주1.png', 1),
(17, 6, '선화공주 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주2.png', 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주2.png', 2),
(18, 6, '선화공주 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주3.png', 'TODO_IMAGE_URL/collection-items/seonhwa/frames/선화공주3.png', 3),
(19, 7, '승려 도림 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림1.png', 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림1.png', 1),
(20, 7, '승려 도림 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림2.png', 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림2.png', 2),
(21, 7, '승려 도림 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림3.png', 'TODO_IMAGE_URL/collection-items/dorim/frames/승려 도림3.png', 3),
(22, 8, '백제 백성 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성1.png', 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성1.png', 1),
(23, 8, '백제 백성 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성2.png', 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성2.png', 2),
(24, 8, '백제 백성 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성3.png', 'TODO_IMAGE_URL/collection-items/baekje-people/frames/백제 백성3.png', 3),
(25, 9, '삼천궁녀 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀1.png', 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀1.png', 1),
(26, 9, '삼천궁녀 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀2.png', 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀2.png', 2),
(27, 9, '삼천궁녀 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀3.png', 'TODO_IMAGE_URL/collection-items/samcheon-gungnyeo/frames/삼천궁녀3.png', 3),
(28, 10, '복신 프레임 1', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/boksin/frames/복신1.png', 'TODO_IMAGE_URL/collection-items/boksin/frames/복신1.png', 1),
(29, 10, '복신 프레임 2', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/boksin/frames/복신2.png', 'TODO_IMAGE_URL/collection-items/boksin/frames/복신2.png', 2),
(30, 10, '복신 프레임 3', NULL, NULL, NULL, 'TODO_IMAGE_URL/collection-items/boksin/frames/복신3.png', 'TODO_IMAGE_URL/collection-items/boksin/frames/복신3.png', 3);

SELECT setval('collection_item_id_seq', 31, true);
SELECT setval('collection_item_pose_id_seq', 30, true);

COMMIT;

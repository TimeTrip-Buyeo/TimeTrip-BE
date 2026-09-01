-- 운영/seed 데이터에 TODO 이미지/오디오 URL이 남아있는지 확인하는 검증 SQL입니다.
-- 결과가 0건이어야 비공개 테스트/배포 데이터로 안전합니다.

SELECT 'collection_item.card_image_url' AS column_name, id, name_ko, card_image_url AS value
FROM collection_item
WHERE card_image_url LIKE 'TODO_%'
UNION ALL
SELECT 'collection_item.detail_image_url', id, name_ko, detail_image_url
FROM collection_item
WHERE detail_image_url LIKE 'TODO_%'
UNION ALL
SELECT 'collection_item.before_image_url', id, name_ko, before_image_url
FROM collection_item
WHERE before_image_url LIKE 'TODO_%'
UNION ALL
SELECT 'collection_item_pose.pose_image_url', id, name_ko, pose_image_url
FROM collection_item_pose
WHERE pose_image_url LIKE 'TODO_%'
UNION ALL
SELECT 'collection_item_pose.thumbnail_url', id, name_ko, thumbnail_url
FROM collection_item_pose
WHERE thumbnail_url LIKE 'TODO_%'
UNION ALL
SELECT 'audio_file.file_path', id, language, file_path
FROM audio_file
WHERE file_path LIKE 'TODO_%'
ORDER BY column_name, id;

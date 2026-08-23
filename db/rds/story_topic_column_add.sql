-- Adds a topic column set to story so that several per-spot story rows can be
-- grouped into a single 대주제 card on the 도감 topic list (GET /api/collections),
-- now that story is a per-spot row again instead of one row shared across spots.
-- Additive only; does not touch existing title/content data.
BEGIN;

ALTER TABLE story
    ADD COLUMN IF NOT EXISTS topic_ko character varying(200),
    ADD COLUMN IF NOT EXISTS topic_en character varying(200),
    ADD COLUMN IF NOT EXISTS topic_ja character varying(200),
    ADD COLUMN IF NOT EXISTS topic_zh character varying(200);

COMMIT;

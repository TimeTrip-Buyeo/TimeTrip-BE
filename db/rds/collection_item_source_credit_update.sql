-- Adds and fills artifact source credits without deleting existing data.
BEGIN;

ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS source_credit TEXT;

UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관(e뮤지엄), 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 11 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [한국민족문화대백과사전, 작성자:한국학중앙연구원]의 공공저작물을 이용하였습니다.' WHERE id = 12 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립부여박물관(e뮤지엄), 작성자:국립부여박물관]의 공공저작물을 이용하였습니다.' WHERE id = 13 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산포털, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 14 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관(e뮤지엄), 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 15 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관, 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 16 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산포털, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 17 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산청 보도자료, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 18 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립부여박물관(e뮤지엄), 작성자:국립부여박물관]의 공공저작물을 이용하였습니다.' WHERE id = 19 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립부여박물관(e뮤지엄), 작성자:국립부여박물관]의 공공저작물을 이용하였습니다.' WHERE id = 20 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관(e뮤지엄), 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 21 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관(e뮤지엄), 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 22 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립부여박물관(e뮤지엄), 작성자:국립부여박물관]의 공공저작물을 이용하였습니다.' WHERE id = 23 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립중앙박물관(e뮤지엄), 작성자:국립중앙박물관]의 공공저작물을 이용하였습니다.' WHERE id = 24 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산포털, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 25 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립문화유산연구원, 작성자:국립문화유산연구원]의 공공저작물을 이용하였습니다.' WHERE id = 26 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립문화유산연구원, 작성자:국립문화유산연구원]의 공공저작물을 이용하였습니다.' WHERE id = 27 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산포털, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 28 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국립부여박물관(e뮤지엄), 작성자:국립부여박물관]의 공공저작물을 이용하였습니다.' WHERE id = 29 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 이미지는 TimeTrip에서 생성한 이미지입니다.' WHERE id = 30 AND type = 'artifact';
UPDATE collection_item SET source_credit = '본 저작물은 공공누리 제[유형번호]유형에 따라 [국가유산청 보도자료, 작성자:국가유산청]의 공공저작물을 이용하였습니다.' WHERE id = 31 AND type = 'artifact';

COMMIT;

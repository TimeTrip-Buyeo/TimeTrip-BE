-- Adds collection detail metadata for the Figma collection detail screen.
-- Safe to run repeatedly. This does not delete existing user/photo data.

BEGIN;

ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS short_description_ko varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS short_description_en varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS short_description_jp varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS short_description_zh varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS location_ko varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS location_en varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS location_jp varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS location_zh varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS period_ko varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS period_en varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS period_jp varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS period_zh varchar(200);
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS main_feature_ko text;
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS main_feature_en text;
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS main_feature_jp text;
ALTER TABLE collection_item ADD COLUMN IF NOT EXISTS main_feature_zh text;

UPDATE collection_item SET short_description_ko = '백제 제29대 국왕', location_ko = '백제 사비', period_ko = '재위 599년~600년', main_feature_ko = '불교를 바탕으로 왕권을 강화하고 왕흥사 창건을 추진한 왕입니다.' WHERE id = 1;
UPDATE collection_item SET short_description_ko = '백제 제30대 국왕', location_ko = '백제 사비', period_ko = '재위 600년~641년', main_feature_ko = '사비 시대 왕권 강화와 궁남지 조성의 이야기와 연결되는 인물입니다.' WHERE id = 2;
UPDATE collection_item SET short_description_ko = '백제 제26대 국왕', location_ko = '웅진·사비', period_ko = '재위 523년~554년', main_feature_ko = '웅진에서 사비로 도읍을 옮기고 새로운 왕도 체제를 연 왕입니다.' WHERE id = 3;
UPDATE collection_item SET short_description_ko = '백제 제31대 국왕', location_ko = '백제 사비', period_ko = '재위 641년~660년', main_feature_ko = '백제의 마지막 왕으로 사비 함락과 백제 멸망의 중심 인물입니다.' WHERE id = 4;
UPDATE collection_item SET short_description_ko = '백제 말기의 장군', location_ko = '황산벌', period_ko = '7세기', main_feature_ko = '황산벌 전투에서 백제의 마지막 방어를 이끈 장군입니다.' WHERE id = 5;
UPDATE collection_item SET short_description_ko = '서동요 설화 속 공주', location_ko = '신라·백제', period_ko = '6~7세기 추정', main_feature_ko = '무왕과 연결되어 전해지는 서동요 설화 속 인물입니다.' WHERE id = 6;
UPDATE collection_item SET short_description_ko = '고구려의 승려', location_ko = '고구려·백제', period_ko = '5세기', main_feature_ko = '백제 정세를 흔든 계략의 이야기 속에 등장하는 승려입니다.' WHERE id = 7;
UPDATE collection_item SET short_description_ko = '사비 시대의 백성', location_ko = '백제 사비', period_ko = '6~7세기', main_feature_ko = '사비 도성에서 살아가며 백제의 문화와 일상을 이어간 사람들을 상징합니다.' WHERE id = 8;
UPDATE collection_item SET short_description_ko = '낙화암 설화 속 궁녀', location_ko = '낙화암', period_ko = '660년 전후', main_feature_ko = '백제 멸망의 비극을 상징하는 설화적 존재입니다.' WHERE id = 9;
UPDATE collection_item SET short_description_ko = '백제 부흥운동의 주역', location_ko = '백제 부흥운동 지역', period_ko = '7세기', main_feature_ko = '멸망 이후 백제 부흥운동을 이끈 인물입니다.' WHERE id = 10;

UPDATE collection_item SET short_description_ko = '전투와 방어를 떠올리게 하는 철제 무기', location_ko = '연천 일대 출토', period_ko = '삼국시대', main_feature_ko = '전투와 방어의 현장을 떠올리게 하는 철제 무기 유물입니다.' WHERE id = 11;
UPDATE collection_item SET short_description_ko = '정사암 회의와 하늘의 뜻을 상징하는 비석', location_ko = '천정대 일대', period_ko = '백제 사비기', main_feature_ko = '천정대와 하늘의 뜻을 묻던 의례의 분위기를 보여주는 비석 자료입니다.' WHERE id = 12;
UPDATE collection_item SET short_description_ko = '생활과 저장 문화를 보여주는 토기', location_ko = '부여 지역', period_ko = '백제', main_feature_ko = '백제인의 생활과 저장 문화를 보여주는 달걀형 토기입니다.' WHERE id = 13;
UPDATE collection_item SET short_description_ko = '구드래 일대 건축 흔적을 보여주는 초석', location_ko = '구드래 일원', period_ko = '백제', main_feature_ko = '구드래 일대 건축 흔적을 보여주는 초석 유물입니다.' WHERE id = 14;
UPDATE collection_item SET short_description_ko = '백제 멸망 이후의 기록', location_ko = '정림사지 오층석탑', period_ko = '660년 이후', main_feature_ko = '백제 이후의 기억과 기록을 전하는 비문 자료입니다.' WHERE id = 15;
UPDATE collection_item SET short_description_ko = '백제 외교를 상징하는 칼의 모형', location_ko = '일본 이소노카미 신궁 소장품 참고', period_ko = '4세기', main_feature_ko = '백제의 외교와 장인 기술을 상징하는 칠지도의 모형입니다.' WHERE id = 16;
UPDATE collection_item SET short_description_ko = '정림사지의 불교 조각', location_ko = '부여 정림사지', period_ko = '고려시대 추정', main_feature_ko = '정림사지와 불교 신앙의 흐름을 보여주는 석조 불상입니다.' WHERE id = 17;
UPDATE collection_item SET short_description_ko = '사비 행정 기록을 담은 나무 문서', location_ko = '부여 사비도성 일대', period_ko = '6세기', main_feature_ko = '사비 왕도 행정과 기록 문화를 보여주는 나무 문서입니다.' WHERE id = 18;
UPDATE collection_item SET short_description_ko = '제사에 사용된 토기 받침', location_ko = '부여 지역', period_ko = '백제', main_feature_ko = '제사와 의례에 사용된 백제 토기 문화를 보여주는 유물입니다.' WHERE id = 19;
UPDATE collection_item SET short_description_ko = '백제인의 장신구', location_ko = '부여 지역', period_ko = '백제', main_feature_ko = '백제인의 장신구 문화와 섬세한 생활 미감을 보여주는 유물입니다.' WHERE id = 20;
UPDATE collection_item SET short_description_ko = '백제 사찰 건축의 연꽃무늬 기와', location_ko = '정림사지', period_ko = '백제', main_feature_ko = '정림사와 백제 사찰 건축의 아름다움을 보여주는 연꽃무늬 기와입니다.' WHERE id = 21;
UPDATE collection_item SET short_description_ko = '무량사의 고려시대 석탑', location_ko = '부여 무량사', period_ko = '고려 초기', main_feature_ko = '무량사의 오랜 역사와 고려 초기 석탑 양식을 보여주는 탑입니다.' WHERE id = 22;
UPDATE collection_item SET short_description_ko = '능산리사지의 사리 봉안 유물', location_ko = '부여 능산리사지', period_ko = '백제', main_feature_ko = '백제 왕실 불교와 능산리사지의 위상을 보여주는 사리 봉안 유물입니다.' WHERE id = 23;
UPDATE collection_item SET short_description_ko = '백제 불교미술을 보여주는 금동 불상', location_ko = '부여 지역', period_ko = '백제', main_feature_ko = '백제 불교미술의 섬세함과 신앙 세계를 보여주는 불상입니다.' WHERE id = 24;
UPDATE collection_item SET short_description_ko = '백제 왕실 공예의 걸작', location_ko = '부여 능산리사지', period_ko = '6세기 말~7세기 초', main_feature_ko = '국보 제287호로, 백제의 우수한 금속 공예 기술과 도교·불교 사상이 융합된 걸작입니다.' WHERE id = 25;
UPDATE collection_item SET short_description_ko = '사비 도성의 상징적 석탑', location_ko = '부여 정림사지', period_ko = '백제', main_feature_ko = '사비 도성 중심 사찰의 상징이자 백제 석탑 양식의 대표 유산입니다.' WHERE id = 26;
UPDATE collection_item SET short_description_ko = '궁남지의 생활·행정 흔적', location_ko = '부여 궁남지', period_ko = '백제', main_feature_ko = '궁남지 일대의 행정과 생활 흔적을 보여주는 출토 목간입니다.' WHERE id = 27;
UPDATE collection_item SET short_description_ko = '무량사의 불교 신앙을 보여주는 불상', location_ko = '부여 무량사', period_ko = '조선시대', main_feature_ko = '무량사의 신앙 공간과 불교 조각 전통을 보여주는 불상입니다.' WHERE id = 28;
UPDATE collection_item SET short_description_ko = '왜계 토기 문화를 보여주는 조각', location_ko = '부여 지역', period_ko = '백제', main_feature_ko = '백제와 주변 지역의 교류를 짐작하게 하는 토기 조각입니다.' WHERE id = 29;
UPDATE collection_item SET short_description_ko = '고란사 전설과 연결된 식물', location_ko = '부여 고란사 일대', period_ko = '현대 생성 이미지', main_feature_ko = '고란사와 낙화암 일대의 전설과 자연 이미지를 함께 담은 식물입니다.' WHERE id = 30;
UPDATE collection_item SET short_description_ko = '사비 도성을 둘러싼 외곽 성벽', location_ko = '부여 나성', period_ko = '백제', main_feature_ko = '사비 도성을 둘러 보호하던 백제 외곽 성벽의 흔적입니다.' WHERE id = 31;

COMMIT;

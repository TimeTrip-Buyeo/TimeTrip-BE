# RDS bootstrap SQL

로컬 PostgreSQL의 운영성 데이터만 RDS에 옮기기 위한 SQL입니다.

## Files

- `schema.sql`: PostGIS extension 및 현재 애플리케이션 테이블 구조
- `seed.sql`: `spot` 초기 데이터만 포함
- `story_audio_seed.sql`: story 및 audio_file 초기 데이터
- `collection_item_seed.sql`: collection_item 및 collection_item_pose 초기 데이터
- `audio_file_update.sql`: audio_file의 실제 S3 오디오 URL 반영
- `collection_item_image_update.sql`: collection_item/collection_item_pose의 실제 S3 이미지 URL 반영
- `verify_media_url_placeholders.sql`: TODO 이미지/오디오 URL 잔존 여부 검증

`users`, `selfie_photo`, `user_collection`, `collage`, `collage_photo` 등 사용자/테스트 데이터는 seed에서 제외합니다.

## Local Docker restore test

Docker Desktop을 실행한 뒤 아래 명령으로 RDS 적용 전에 복원 테스트를 할 수 있습니다.

```bash
docker run --name timetrip-rds-test \
  -e POSTGRES_DB=timetrip \
  -e POSTGRES_USER=timetrip \
  -e POSTGRES_PASSWORD=timetrip \
  -p 5433:5432 \
  -d postgis/postgis:16-3.4
```

```bash
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/schema.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/seed.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/story_audio_seed.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/collection_item_seed.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/audio_file_update.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/collection_item_image_update.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -f db/rds/verify_media_url_placeholders.sql
psql -h localhost -p 5433 -U timetrip -d timetrip -c "select id, name_ko, spot_type from spot order by id;"
```

테스트 컨테이너 정리:

```bash
docker rm -f timetrip-rds-test
```

## RDS apply

RDS 담당자가 endpoint와 계정을 만든 뒤 아래처럼 적용합니다.

```bash
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/schema.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/seed.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/story_audio_seed.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/collection_item_seed.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/audio_file_update.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/collection_item_image_update.sql
psql -h <RDS_ENDPOINT> -p 5432 -U <RDS_USERNAME> -d timetrip_db -f db/rds/verify_media_url_placeholders.sql
```

`verify_media_url_placeholders.sql` 결과가 0건이어야 비공개 테스트/배포 데이터로 사용합니다.
RDS 보안그룹은 EC2 보안그룹에서 5432 접근을 허용해야 합니다.

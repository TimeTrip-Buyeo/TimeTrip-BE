BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS spot_id bigint;

DO $$
DECLARE
    v_story_id bigint;
    v_script_en text := 'Buyeo Naseong Fortress is the outer city wall that once protected Sabi, the capital of Baekje.
When King Seong moved the capital to Sabi in 538, Baekje needed more than palaces, temples, and roads.
It needed a broad defensive boundary that could hold the entire capital together.
That boundary was Naseong.

The fortress stretched for more than six kilometers, following the natural ridges and low ground around the city.
It did not simply block an entrance.
It wrapped around the capital, separating the royal city from the outside and protecting the people, storehouses, temples, and government offices within.

What makes Buyeo Naseong especially important is its engineering.
In soft or wet ground, builders strengthened the foundation first.
They laid stones, packed earth in layers, and shaped the wall so that it could stand firmly for a long time.
The result was one of the earliest planned outer city walls in East Asia.

Today, only parts of the wall remain.
But if you follow the low traces of earth and stone, you can still imagine the scale of the Sabi capital.
Buyeo Naseong reminds us that Baekje was not only a kingdom of elegant art and Buddhism.
It was also a kingdom with advanced urban planning, construction skill, and a clear vision for its capital.';
    v_script_ja text := '扶余羅城は、百済の都であった泗沘を守るために築かれた外郭の城壁です。
538年、聖王が都を泗沘へ移したとき、百済には宮殿や寺院、道路だけでなく、
都全体を包み込む大きな防御施設が必要でした。
その役割を担ったのが羅城です。

羅城は、自然の尾根や低地を利用しながら、六キロメートルを超える長さで都の外側をめぐっていました。
単に一つの入口をふさぐ城ではありません。
王都の内側と外側を分け、宮殿、寺院、倉庫、役所、そして人々の暮らしを守るための境界でした。

扶余羅城が重要なのは、その土木技術にもあります。
地盤が弱い場所では、まず基礎を固めました。
石を敷き、土を何層にも突き固め、長い年月に耐えられるように城壁を築いたのです。
このような計画的な外郭城壁は、東アジアでも早い時期の例として評価されています。

現在残っているのは、城壁の一部にすぎません。
しかし、低く続く土と石の跡をたどると、かつての泗沘都城の広がりを想像することができます。
扶余羅城は、百済が美しい工芸と仏教文化だけでなく、
高度な都市計画と建築技術を備えた国であったことを静かに伝えています。';
    v_script_zh text := '扶余罗城，是为了守护百济都城泗沘而修筑的外围城墙。
公元538年，圣王迁都泗沘时，百济需要的不只是宫殿、寺院和道路。
它还需要一道能够包围整座都城的防御边界。
这道边界，就是罗城。

罗城依托自然山脊和低洼地形，围绕都城延伸，全长超过六公里。
它并不是只防守某一个入口的城墙。
它把王都内部与外部区分开来，保护宫殿、寺院、仓库、官署，以及生活在城中的人们。

扶余罗城的重要价值，还体现在它的土木技术上。
在地基松软或潮湿的地方，工匠们会先加固基础。
他们铺设石块，分层夯实泥土，并调整城墙结构，使它能够长期保持稳固。
这种有计划的外围都城城墙，在东亚也属于较早的实例。

今天，我们看到的只是一部分城墙遗迹。
但是沿着低低延续的土石痕迹前行，仍然可以想象昔日泗沘都城的规模。
扶余罗城告诉我们，百济不仅拥有优雅的工艺和佛教文化，
也具备成熟的城市规划能力、建筑技术，以及守护都城的清晰构想。';
BEGIN
    SELECT id
    INTO v_story_id
    FROM story
    WHERE spot_id = 5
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
            content_en,
            content_ja,
            content_zh
        )
        VALUES (
            5,
            'NORMAL',
            NULL,
            NULL,
            '부여나성 일반 가이드',
            'Buyeo Naseong Fortress General Guide',
            '扶余羅城 一般ガイド',
            '扶余罗城一般导览',
            v_script_en,
            v_script_ja,
            v_script_zh
        )
        RETURNING id INTO v_story_id;
    ELSE
        UPDATE story
        SET
            story_type = 'NORMAL',
            start_month = NULL,
            end_month = NULL,
            title_ko = COALESCE(NULLIF(title_ko, ''), '부여나성 일반 가이드'),
            title_en = 'Buyeo Naseong Fortress General Guide',
            title_ja = '扶余羅城 一般ガイド',
            title_zh = '扶余罗城一般导览',
            content_en = v_script_en,
            content_ja = v_script_ja,
            content_zh = v_script_zh
        WHERE id = v_story_id;
    END IF;

    DELETE FROM audio_file
    WHERE story_id = v_story_id
      AND lower(language) IN ('en', 'ja', 'zh');

    INSERT INTO audio_file (
        story_id,
        spot_id,
        language,
        file_path,
        duration_sec,
        script
    )
    VALUES (
        v_story_id,
        5,
        'en',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B6%80%EC%97%AC%EB%82%98%EC%84%B1_all_en.mp3',
        76,
        v_script_en
    ),
    (
        v_story_id,
        5,
        'ja',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B6%80%EC%97%AC%EB%82%98%EC%84%B1_all_ja.mp3',
        89,
        v_script_ja
    ),
    (
        v_story_id,
        5,
        'zh',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B6%80%EC%97%AC%EB%82%98%EC%84%B1_all_zh.mp3',
        88,
        v_script_zh
    );
END $$;

COMMIT;

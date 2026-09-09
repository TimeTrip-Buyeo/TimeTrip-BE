BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS spot_id bigint;

DO $$
DECLARE
    v_gungnamji_story_id bigint;
    v_royal_tombs_story_id bigint;
    v_gungnamji_script_ja text := '宮南池は、百済の王宮の南に造られた庭園の池です。
名前の宮南池とは、宮殿の南にある池という意味を持っています。
現在は静かな公園のように見えますが、この場所には百済王室の庭園文化と都市計画の記憶が残っています。

『三国史記』には、634年、武王が宮殿の南に池を掘らせたと記されています。
水を二十里あまり離れた場所から引き、岸には柳を植え、池の中央には島を造りました。
その島は、仙人が住むと信じられた方丈山をかたどったものだと伝えられています。

宮南池は、単なる水辺ではありませんでした。
王と貴族が舟遊びを楽しみ、季節の花を眺め、王都の繁栄を感じるための王室庭園でした。
池の水、島、柳、蓮の花が一つになり、百済が思い描いた理想の風景を形にしていたのです。

今日、宮南池には毎年夏になると蓮の花が咲きます。
水面に広がる花を眺めると、百済の人々が自然と技術を組み合わせて作り上げた美意識を感じることができます。
宮南池は、百済が繊細な感性と優れた造園技術を持っていたことを、今も静かに伝えてくれる場所です。';
    v_gungnamji_script_zh text := '宫南池，是百济王宫南侧修建的庭园池塘。
“宫南池”这个名字，本身就有“宫殿南边的池塘”之意。
今天这里看起来像一座安静的公园，但它保存着百济王室庭园文化和都城规划的记忆。

据《三国史记》记载，公元634年，武王下令在宫殿南边开凿池塘。
池水从二十里以外引来，池边种植柳树，池中央还建造了一座小岛。
这座岛据说模仿了传说中神仙居住的方丈山。

宫南池并不只是普通的水池。
它是王和贵族乘船游赏、欣赏四季景色、感受王都繁荣的王室庭园。
水面、岛屿、柳树和莲花组合在一起，呈现出百济人心中理想的风景。

如今，每到夏天，宫南池依然会开满莲花。
望着水面上盛开的莲花，可以感受到百济人把自然之美与造园技术结合起来的审美意识。
宫南池静静地告诉我们，百济不仅拥有优雅的文化，也拥有高超而细腻的庭园营造能力。';
    v_royal_tombs_script_ja text := '扶余王陵園は、百済の泗沘時代の王と王族が眠っていると考えられる古墳群です。
かつては陵山里古墳群と呼ばれ、現在は百済王陵園という名前で知られています。
静かな丘の上に並ぶ墓は、百済最後の都であった泗沘の歴史を今に伝えています。

ここに残る墓は、横穴式石室を持つ古墳です。
外から見ると低い丘のように見えますが、その内側には丁寧に整えられた石室が造られていました。
王や王族を葬る空間であっただけに、構造や配置には百済王室の格式が込められています。

王陵園のすぐ近くには、陵山里寺址があります。
この寺は王陵を守り、亡き王たちの冥福を祈る王室の願いと深く結びついていたと考えられます。
ここからは百済金銅大香炉や昌王銘石造舎利龕など、百済文化を代表する重要な遺物も発見されました。

扶余王陵園を歩くと、華やかな王宮ではなく、王朝の記憶を静かに守る場所に立っていることがわかります。
土の下に眠る墓と、そばに残る寺の跡は、百済の王室文化、仏教信仰、そして滅びた都への記憶を今も語り続けています。';
BEGIN
    SELECT id
    INTO v_gungnamji_story_id
    FROM story
    WHERE spot_id = 6
      AND story_type = 'NORMAL'
    ORDER BY id
    LIMIT 1;

    IF v_gungnamji_story_id IS NULL THEN
        INSERT INTO story (
            spot_id,
            story_type,
            start_month,
            end_month,
            title_ko,
            title_ja,
            title_zh,
            content_ja,
            content_zh
        )
        VALUES (
            6,
            'NORMAL',
            NULL,
            NULL,
            '궁남지 일반 가이드',
            '宮南池 一般ガイド',
            '宫南池一般导览',
            v_gungnamji_script_ja,
            v_gungnamji_script_zh
        )
        RETURNING id INTO v_gungnamji_story_id;
    ELSE
        UPDATE story
        SET
            story_type = 'NORMAL',
            start_month = NULL,
            end_month = NULL,
            title_ko = COALESCE(NULLIF(title_ko, ''), '궁남지 일반 가이드'),
            title_ja = '宮南池 一般ガイド',
            title_zh = '宫南池一般导览',
            content_ja = v_gungnamji_script_ja,
            content_zh = v_gungnamji_script_zh
        WHERE id = v_gungnamji_story_id;
    END IF;

    DELETE FROM audio_file
    WHERE story_id = v_gungnamji_story_id
      AND lower(language) IN ('ja', 'zh');

    INSERT INTO audio_file (
        story_id,
        spot_id,
        language,
        file_path,
        duration_sec,
        script
    )
    VALUES (
        v_gungnamji_story_id,
        6,
        'ja',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EA%B6%81%EB%82%A8%EC%A7%80_all_ja.mp3',
        87,
        v_gungnamji_script_ja
    ),
    (
        v_gungnamji_story_id,
        6,
        'zh',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EA%B6%81%EB%82%A8%EC%A7%80_all_zh.mp3',
        78,
        v_gungnamji_script_zh
    );

    SELECT id
    INTO v_royal_tombs_story_id
    FROM story
    WHERE spot_id = 4
      AND story_type = 'NORMAL'
    ORDER BY id
    LIMIT 1;

    IF v_royal_tombs_story_id IS NULL THEN
        INSERT INTO story (
            spot_id,
            story_type,
            start_month,
            end_month,
            title_ko,
            title_ja,
            content_ja
        )
        VALUES (
            4,
            'NORMAL',
            NULL,
            NULL,
            '부여왕릉원 일반 가이드',
            '扶余王陵園 一般ガイド',
            v_royal_tombs_script_ja
        )
        RETURNING id INTO v_royal_tombs_story_id;
    ELSE
        UPDATE story
        SET
            story_type = 'NORMAL',
            start_month = NULL,
            end_month = NULL,
            title_ko = COALESCE(NULLIF(title_ko, ''), '부여왕릉원 일반 가이드'),
            title_ja = '扶余王陵園 一般ガイド',
            content_ja = v_royal_tombs_script_ja
        WHERE id = v_royal_tombs_story_id;
    END IF;

    DELETE FROM audio_file
    WHERE story_id = v_royal_tombs_story_id
      AND lower(language) = 'ja';

    INSERT INTO audio_file (
        story_id,
        spot_id,
        language,
        file_path,
        duration_sec,
        script
    )
    VALUES (
        v_royal_tombs_story_id,
        4,
        'ja',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B6%80%EC%97%AC%EC%99%95%EB%A6%89%EC%9B%90_all_ja.mp3',
        83,
        v_royal_tombs_script_ja
    );
END $$;

COMMIT;

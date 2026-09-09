BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS spot_id bigint;

DO $$
DECLARE
    v_gungnamji_story_id bigint;
    v_royal_tombs_story_id bigint;
    v_normal_story_id bigint;
    v_seed record;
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

    FOR v_seed IN
        SELECT *
        FROM (
            VALUES
                (1, '부소산성 일반 가이드', '扶蘇山城 一般ガイド', 'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B6%80%EC%86%8C%EC%82%B0%EC%84%B1_all_ja.mp3', 74, $script$扶蘇山城は、百済の最後の都であった泗沘を守った山城です。
白馬江を見下ろす扶蘇山の尾根に沿って築かれ、王宮の背後を守る防御の拠点でした。
百済時代には泗沘城、または所夫里城とも呼ばれていたと伝えられます。

この城は、普段は王と貴族が白馬江の景色を楽しむ場所でもありました。
しかし戦いの時には、王宮と都を守る最後の砦となりました。
城の中には軍の倉庫跡と伝わる軍倉址、百済の忠臣を祀る三忠祠、日の出を眺める迎日楼などがあります。

扶蘇山城で最もよく知られている場所の一つが落花岩です。
百済滅亡の悲劇を伝える断崖として、今も多くの人が訪れます。
美しい自然の中に、王都の栄光と滅亡の記憶が重なっているのです。

扶蘇山城を歩くと、百済がどのように都を守り、白馬江と山を利用して都市を築いたのかを感じることができます。
この山城は、百済の歴史を静かに包み込む、泗沘時代を代表する遺跡です。$script$),
                (2, '낙화암 일반 가이드', '落花岩 一般ガイド', 'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%82%99%ED%99%94%EC%95%94_all_ja.mp3', 76, $script$落花岩は、扶蘇山城の西の端、白馬江を見下ろす断崖です。
川の上にそびえる岩肌は美しく見えますが、この場所には百済滅亡の悲しい記憶が重ねられています。

伝説では、660年に百済が滅びる時、王宮の女性たちが敵に捕らえられることを拒み、この岩から白馬江へ身を投げたといわれます。
その姿が花びらのように散ったことから、後に落花岩と呼ばれるようになったと伝えられます。

歴史的な事実として細かな内容をすべて確認することは難しいですが、落花岩は百済の最後を象徴する場所として長く記憶されてきました。
岩の近くには、百済の女性たちを慰霊するために建てられた百花亭があります。
そこから眺める白馬江の流れは、静かでありながら深い余韻を残します。

落花岩は、単なる景勝地ではありません。
王都の美しい風景と、滅びた国への哀しみが同時に感じられる場所です。
白馬江を見下ろすこの断崖は、百済の最後の瞬間を今も静かに語り続けています。$script$),
                (3, '정림사지 5층 석탑 일반 가이드', '定林寺址五重石塔 一般ガイド', 'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EC%A0%95%EB%A6%BC%EC%82%AC%EC%A7%80_all_ja.mp3', 77, $script$定林寺址五重石塔は、百済の都であった泗沘の中心に建てられた寺、定林寺の跡に残る石塔です。
定林寺は六世紀中ごろに創建されたと考えられ、百済の王都を代表する寺院でした。

この五重石塔は、百済石塔の美しさをよく伝えています。
全体の姿は安定していて、屋根石は薄く広がり、木造建築のような柔らかな印象を持っています。
石で造られていながら、重すぎず、優雅で整った比例を見せる点が大きな特徴です。

しかし、この塔には百済滅亡の記憶も刻まれています。
660年、唐の将軍蘇定方が百済を平定したことを記す文字を塔に刻みました。
本来は仏教の信仰を象徴する塔でしたが、一時は勝利を記念する碑のように扱われたのです。

現在、定林寺の建物は残っていません。
それでも五重石塔は、百済の洗練された建築技術と、滅亡の歴史を同時に伝えています。
静かに立つこの塔は、泗沘百済の栄光と痛みを今に残す大切な文化遺産です。$script$),
                (12, '고란사 일반 가이드', '皐蘭寺 一般ガイド', 'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EA%B3%A0%EB%9E%80%EC%82%AC_all_ja.mp3', 76, $script$皐蘭寺は、扶蘇山城の北側、白馬江に面した崖の下にある小さな寺です。
川と岩壁に囲まれた静かな場所にあり、百済の最後の都であった泗沘の風景を深く感じることができます。

皐蘭寺という名前は、寺の後ろの岩の間に育つ皐蘭草に由来すると伝えられます。
昔、この場所の湧き水に皐蘭草の葉を浮かべて王に差し出したという話も残っています。
そのため皐蘭寺は、百済王室と白馬江の物語が重なる場所として親しまれてきました。

寺の近くには落花岩があり、百済滅亡の悲劇を伝える場所ともつながっています。
美しい川の景色の中に、王都の華やかさと最後の悲しみが同時に残っているのです。

現在の皐蘭寺は大きな寺院ではありません。
しかし、白馬江の流れ、岩壁、湧き水、皐蘭草にまつわる伝説が一つになり、百済の記憶を静かに伝えています。
この場所に立つと、自然の美しさの中に残された歴史の深さを感じることができます。$script$),
                (13, '구드래나루터 선착장 일반 가이드', 'クドゥレ渡し場 一般ガイド', 'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EA%B5%AC%EB%93%9C%EB%9E%98%EB%82%98%EB%A3%A8%ED%84%B0_all_ja.mp3', 79, $script$クドゥレ渡し場は、白馬江沿いにあった古い渡し場です。
百済の都が泗沘に置かれていた時代、この川辺は人と物が行き交う重要な交通の拠点でした。
白馬江は単なる川ではなく、百済を外の世界とつなぐ道でもあったのです。

この場所からは、中国や倭へ向かう使節、学者、僧侶、技術者たちが船に乗ったと考えられます。
百済の文化、仏教、医学、暦、建築技術は、こうした水路を通じて海の向こうへ伝わっていきました。
クドゥレは、百済の国際交流を支えた入口の一つでした。

一方で、660年に百済が滅びる時、この川は別れの道にもなりました。
王族や人々が唐へ連れて行かれ、また一部の人々は海を渡って倭へ向かったと伝えられます。
交流の港であった場所が、滅亡の記憶を抱える場所にもなったのです。

今のクドゥレ渡し場は静かな川辺ですが、かつてここには多くの船と人々の声がありました。
白馬江の流れを眺めると、百済が東アジアとつながっていた時代の広がりを想像することができます。$script$)
        ) AS seed(spot_id, title_ko, title_ja, file_path, duration_sec, script)
    LOOP
        SELECT id
        INTO v_normal_story_id
        FROM story
        WHERE spot_id = v_seed.spot_id
          AND story_type = 'NORMAL'
        ORDER BY id
        LIMIT 1;

        IF v_normal_story_id IS NULL THEN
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
                v_seed.spot_id,
                'NORMAL',
                NULL,
                NULL,
                v_seed.title_ko,
                v_seed.title_ja,
                v_seed.script
            )
            RETURNING id INTO v_normal_story_id;
        ELSE
            UPDATE story
            SET
                story_type = 'NORMAL',
                start_month = NULL,
                end_month = NULL,
                title_ko = COALESCE(NULLIF(title_ko, ''), v_seed.title_ko),
                title_ja = v_seed.title_ja,
                content_ja = v_seed.script
            WHERE id = v_normal_story_id;
        END IF;

        DELETE FROM audio_file
        WHERE story_id = v_normal_story_id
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
            v_normal_story_id,
            v_seed.spot_id,
            'ja',
            v_seed.file_path,
            v_seed.duration_sec,
            v_seed.script
        );
    END LOOP;
END $$;

COMMIT;

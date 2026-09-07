-- Add DB/S3 fallback audio for Cheonjeongdae.
--
-- Why this exists:
-- - Odii keyword/location lookup does not reliably return a playable audio URL for Cheonjeongdae.
-- - The app needs a playable basic audio guide for MAIN spotId 7.
--
-- Before running this SQL on production, upload the generated mp3 files to:
-- s3://timetrip-152500409350-ap-northeast-2-an/audio-guides/normal/normal_일반가이드_천정대_all_{language}.mp3

BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS spot_id bigint;

DO $$
DECLARE
    v_story_id bigint;
    v_script_ko text := '하늘에 뜻을 묻던 자리, 천정대

여러분이 지금 바라보는 곳은 백마강을 내려다보는 바위 절벽, 천정대입니다.
천정대는 백제 사비 시기 귀족 회의였던 정사암 회의와 관련해 전해지는 장소입니다.
왕을 새로 세우거나 나라의 큰일을 정할 때, 신하들은 후보자의 이름을 적어 상자에 넣고,
이 바위 위에 두었다고 전해집니다.
며칠 뒤 상자를 열어 이름 위에 도장이 찍힌 사람을 하늘이 선택한 인물로 여겼다는 이야기입니다.

이 전승은 백제의 정치를 잘 보여줍니다.
왕의 힘만으로 모든 것이 결정된 것이 아니라,
귀족들의 합의와 하늘의 뜻이라는 상징이 함께 작동했던 것이죠.
그래서 천정대는 단순한 전망대가 아니라,
백제 사람들이 권력과 질서, 그리고 나라의 운명을 어떻게 받아들였는지를 보여주는 장소입니다.

천정대 아래로는 백마강이 흐르고, 강 건너에는 사비 도성의 흔적들이 이어집니다.
강과 절벽, 그리고 도성을 바라볼 수 있는 이 자리는
백제 사람들이 중요한 결정을 의식처럼 받아들이기에 알맞은 무대였을지도 모릅니다.
역사 기록과 전설이 완전히 같은 것은 아니지만,
이야기가 오래 전해졌다는 사실만으로도 이곳이 백제 사람들에게 특별한 장소였음을 알 수 있습니다.

지금은 조용한 강바람과 바위만 남아 있지만,
이곳에는 사비 도성을 움직였던 긴장과 선택의 순간이 겹겹이 쌓여 있습니다.
잠시 백마강을 바라보며, 하늘의 뜻을 기다리던 백제 사람들의 마음을 떠올려 보세요.';
    v_script_en text := 'Cheonjeongdae, Where Baekje Asked the Will of Heaven

The place you are looking at now is Cheonjeongdae, a rocky cliff overlooking the Baengmagang River.
Cheonjeongdae is remembered in connection with Jeongsaam, a council of nobles during Baekje''s Sabi period.
According to tradition, when the kingdom had to choose a new king or make an important decision,
officials wrote the names of candidates, placed them in a box,
and left the box on this rock.
After several days, the name marked with a seal was believed to be the person chosen by heaven.

This story tells us something important about Baekje politics.
Decisions were not made only by the king''s authority.
They were also shaped by noble agreement and by the symbolic idea of heaven''s will.
For that reason, Cheonjeongdae is more than a scenic viewpoint.
It is a place that reveals how the people of Baekje understood power, order, and the fate of their kingdom.

Below Cheonjeongdae flows the Baengmagang River, and beyond it lie traces of the old Sabi capital.
With the river, the cliff, and the capital landscape gathered in one view,
this place may have felt like a stage for decisions that needed solemn meaning.
History and legend are not always the same,
but the fact that this story continued to be told shows how special this place remained in Baekje memory.

Today, only the quiet river wind and the rock remain.
But this place still holds the tension of choices that once shaped the Sabi capital.
As you look over the Baengmagang River, imagine the people of Baekje waiting for heaven''s answer.';
    v_script_ja text := '天政台、天の意思を問うた場所

皆さんが今ご覧になっている場所は、白馬江を見下ろす岩場、天政台です。
天政台は、百済の泗沘時代に行われた貴族会議、政事巌会議と関わる場所として伝えられています。
新しい王を立てる時や、国の大きな事を決める時、
臣下たちは候補者の名前を書いて箱に入れ、
この岩の上に置いたといわれます。
数日後に箱を開け、名前の上に印が押されていた人物を、
天が選んだ人と考えたという伝承です。

この話は、百済の政治の特徴をよく示しています。
すべてが王の力だけで決まったのではなく、
貴族たちの合意と、天の意思という象徴がともに働いていたのです。
そのため天政台は、ただ景色を眺める場所ではありません。
百済の人々が権力、秩序、そして国の運命をどのように受け止めていたのかを伝える場所です。

天政台の下には白馬江が流れ、その向こうにはかつての泗沘の都の痕跡が続いています。
この物語が長く語り継がれてきたこと自体が、
天政台が百済の記憶の中で特別な場所であったことを物語っています。

今は静かな川風と岩だけが残っています。
しかしここには、泗沘の都を動かした選択の瞬間が積み重なっています。
白馬江を眺めながら、天の答えを待っていた百済の人々の心に思いを寄せてみてください。';
    v_script_zh text := '天政台，向上天询问旨意的地方

各位现在看到的地方，是俯瞰白马江的岩壁，天政台。
天政台被认为与百济泗沘时期的贵族会议，也就是政事岩会议有关。
相传在推举新王，或决定国家大事时，
臣子们会把候选人的名字写下来，放进箱子里，
再把箱子放在这块岩石上。
几天后打开箱子时，名字上被盖上印记的人，
就被认为是上天选定的人。

这个传说很好地展现了百济政治的特点。
国家大事并不只是由国王的权力决定，
也需要贵族之间的协商，以及“天意”这一象征性的认可。
因此，天政台并不只是一个眺望风景的地方。
它也是理解百济人如何看待权力、秩序和国家命运的重要场所。

天政台下方流淌着白马江，江对岸延续着昔日泗沘都城的痕迹。
能够同时望见江水、岩壁和都城风景的这里，
也许正适合作为重大决定的仪式舞台。
这个故事能够长久流传下来，
也说明天政台在百济记忆中是一处特别的地方。

如今，这里只剩下安静的江风和岩石。
但在这片风景之中，仍然叠印着曾经影响泗沘都城的紧张时刻。
请望向白马江，想象百济人等待上天回应时的心情。';
BEGIN
    SELECT id
    INTO v_story_id
    FROM story
    WHERE spot_id = 7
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
            content_ko,
            content_en,
            content_ja,
            content_zh
        )
        VALUES (
            7,
            'NORMAL',
            NULL,
            NULL,
            '천정대 일반 가이드',
            'Cheonjeongdae General Guide',
            '天政台 一般ガイド',
            '天政台一般导览',
            v_script_ko,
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
            title_ko = '천정대 일반 가이드',
            title_en = 'Cheonjeongdae General Guide',
            title_ja = '天政台 一般ガイド',
            title_zh = '天政台一般导览',
            content_ko = v_script_ko,
            content_en = v_script_en,
            content_ja = v_script_ja,
            content_zh = v_script_zh
        WHERE id = v_story_id;
    END IF;

    DELETE FROM audio_file
    WHERE story_id = v_story_id
      AND lower(language) IN ('ko', 'en', 'ja', 'zh');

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
        7,
        'ko',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EC%B2%9C%EC%A0%95%EB%8C%80_all_ko.mp3',
        91,
        v_script_ko
    ),
    (
        v_story_id,
        7,
        'en',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EC%B2%9C%EC%A0%95%EB%8C%80_all_en.mp3',
        85,
        v_script_en
    ),
    (
        v_story_id,
        7,
        'ja',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EC%B2%9C%EC%A0%95%EB%8C%80_all_ja.mp3',
        99,
        v_script_ja
    ),
    (
        v_story_id,
        7,
        'zh',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EC%B2%9C%EC%A0%95%EB%8C%80_all_zh.mp3',
        99,
        v_script_zh
    );
END $$;

COMMIT;

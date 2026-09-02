-- Add DB/S3 fallback audio for Baekje Cultural Land.
--
-- Why this exists:
-- - Odii returns Baekje Cultural Land scripts, but audioUrl is empty.
-- - The app needs a playable basic audio guide for TOUR spotId 11.
--
-- Before running this SQL on production, upload the generated mp3 files to:
-- s3://timetrip-152500409350-ap-northeast-2-an/audio-guides/normal/normal_일반가이드_백제문화단지_all_{language}.mp3

BEGIN;

ALTER TABLE audio_file
    ADD COLUMN IF NOT EXISTS script text;

DO $$
DECLARE
    v_story_id bigint;
    v_script_ko text := '살아나는 백제, 백제문화단지

여러분이 지금 보시는 이곳은 백제의 역사와 문화를 한눈에 볼 수 있는 백제문화단지예요.
첨단 기술을 활용해 백제시대의 다양한 모습을 생생하게 재현한 곳이죠.
그럼 지금부터 저와 함께 백제문화단지에 대해 알아볼까요?

여러분은 백제에 대해서 얼마나 알고 계세요?
삼국시대 한반도의 강국으로 군림했던 백제는 오랜 역사와 뛰어난 문화를 가지고 있었지만,
당시를 알 수 있는 것들이 많이 남아있지 않아서 사람들의 관심을 받지 못했어요.
그래서 찬란했던 백제시대의 역사와 문화를 전 세계에 알리고자
백제의 마지막 수도였던 부여에 백제문화단지를 조성하게 됐죠.

백제문화단지에는 역사서에 적혀있지만, 오랜 시간이 흘러 그 모습을 알 수 없던
백제의 다양한 문화유산이 한자리에 모여 있답니다.
대표적으로 백제 건국 당시의 도성인 위례성과 백제시대를 대표하는 고분들이 재현되어 있어요.
그리고 10여 년의 긴 시간 동안 충분한 고증을 거쳐 조성된 백제 최고의 궁성인 사비궁과
사비시대 왕족들이 나라의 안녕을 위해 기도 드렸던 능사도 보실 수 있죠.
마지막으로 국내 최초의 백제 역사 전문 박물관인 백제역사문화관도 관람하실 수 있으니
놓치지 말고 꼭 살펴보세요.

지금까지 제가 백제문화단지에 대해 간단하게 설명 드렸지만,
이곳에는 제가 말씀드린 것보다 더 많은 볼거리들이 가득하답니다.
그럼 지금부터 당시의 모습을 살펴보고,
체험하며 백제시대를 만끽하는 시간이 되시길 바래요.';
    v_script_en text := 'Reviving Baekje, Baekje Cultural Land

The place you are looking at now is Baekje Cultural Land, where you can see the history and culture of Baekje at a glance.
It vividly recreates many aspects of the Baekje period through advanced technology.
Now, shall we learn about Baekje Cultural Land together?

How much do you know about Baekje?
Baekje was a powerful kingdom on the Korean Peninsula during the Three Kingdoms period.
It had a long history and an outstanding culture, but not many remains from that time have survived,
so it did not always receive as much attention as it deserved.
To share the brilliant history and culture of Baekje with the world,
Baekje Cultural Land was created in Buyeo, the kingdom''s final capital.

At Baekje Cultural Land, many cultural assets of Baekje that were recorded in historical texts,
but whose original appearance had faded with time, have been gathered and recreated in one place.
You can see Wiryeseong, the capital city from the early founding period of Baekje,
and tombs that represent the Baekje period.
You can also visit Sabigung Palace, Baekje''s finest royal palace, recreated through more than ten years of careful historical research,
as well as Neungsa Temple, where the royal family of the Sabi period prayed for the peace of the kingdom.
Finally, do not miss the Baekje History and Culture Museum,
Korea''s first museum dedicated specifically to Baekje history.

I have only given you a brief introduction to Baekje Cultural Land,
but there is much more to see here.
From now on, I hope you enjoy seeing, experiencing,
and fully immersing yourself in the world of Baekje.';
    v_script_ja text := 'よみがえる百済、百済文化団地

皆さんが今ご覧になっているこの場所は、百済の歴史と文化をひと目で見ることができる百済文化団地です。
先端技術を活用し、百済時代のさまざまな姿を生き生きと再現した場所です。
それでは、これから一緒に百済文化団地について見ていきましょう。

皆さんは百済についてどれくらいご存じですか。
三国時代、朝鮮半島の強国として栄えた百済は、長い歴史と優れた文化を持っていました。
しかし、当時を知る手がかりが多く残っていないため、
人々の関心を十分に集められない時期もありました。
そこで、輝かしい百済時代の歴史と文化を世界に伝えるため、
百済最後の都であった扶余に百済文化団地が造られました。

百済文化団地には、歴史書には記録されているものの、
長い時間の中でその姿が分からなくなった百済のさまざまな文化遺産が、
一か所に集められ再現されています。
代表的なものとして、百済建国当時の都である慰礼城や、
百済時代を代表する古墳が再現されています。
また、10年以上にわたる十分な考証を経て造られた百済最高の宮殿、泗沘宮と、
泗沘時代の王族が国の安寧を祈った陵寺も見ることができます。
最後に、韓国初の百済歴史専門博物館である百済歴史文化館もありますので、
ぜひ見逃さずにご覧ください。

ここまで百済文化団地について簡単にご紹介しましたが、
この場所には今お話しした以上に多くの見どころがあります。
これから当時の姿を見て、体験しながら、
百済時代を存分に感じる時間をお過ごしください。';
    v_script_zh text := '复活的百济，百济文化园

各位现在看到的这里，是可以一眼了解百济历史与文化的百济文化园。
这里利用先进技术，生动再现了百济时代的各种面貌。
那么现在，就让我们一起了解百济文化园吧。

各位对百济了解多少呢？
百济曾是三国时代朝鲜半岛上的强国，拥有悠久的历史和灿烂的文化。
但是，由于能够展现当时面貌的遗存并不多，
它曾经没有得到足够的关注。
为了向世界介绍灿烂的百济历史与文化，
人们在百济最后的都城扶余建设了百济文化园。

在百济文化园中，许多记载于史书、
却因岁月流逝而难以确认原貌的百济文化遗产，
被集中在一处并重新再现。
这里代表性地复原了百济建国初期的都城慰礼城，
以及象征百济时代的古墓。
此外，经过十多年充分考证而建成的百济最高宫城泗沘宫，
以及泗沘时代王族为国家安宁祈愿的陵寺，也都可以在这里参观。
最后，韩国首座百济历史专业博物馆百济历史文化馆也位于这里，
请一定不要错过。

刚才只是对百济文化园做了简单介绍，
但这里还有比我所说更多的看点。
希望接下来的时间里，各位能够观看、体验，
尽情感受百济时代的魅力。';
BEGIN
    SELECT id
    INTO v_story_id
    FROM story
    WHERE spot_id = 11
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
            11,
            'NORMAL',
            NULL,
            NULL,
            '백제문화단지 일반 가이드',
            'Baekje Cultural Land General Guide',
            '百済文化団地 一般ガイド',
            '百济文化园一般导览',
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
            title_ko = '백제문화단지 일반 가이드',
            title_en = 'Baekje Cultural Land General Guide',
            title_ja = '百済文化団地 一般ガイド',
            title_zh = '百济文化园一般导览',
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
        language,
        file_path,
        duration_sec,
        script
    )
    VALUES (
        v_story_id,
        'ko',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B0%B1%EC%A0%9C%EB%AC%B8%ED%99%94%EB%8B%A8%EC%A7%80_all_ko.mp3',
        122,
        v_script_ko
    ),
    (
        v_story_id,
        'en',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B0%B1%EC%A0%9C%EB%AC%B8%ED%99%94%EB%8B%A8%EC%A7%80_all_en.mp3',
        NULL,
        v_script_en
    ),
    (
        v_story_id,
        'ja',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B0%B1%EC%A0%9C%EB%AC%B8%ED%99%94%EB%8B%A8%EC%A7%80_all_ja.mp3',
        NULL,
        v_script_ja
    ),
    (
        v_story_id,
        'zh',
        'https://timetrip-152500409350-ap-northeast-2-an.s3.ap-northeast-2.amazonaws.com/audio-guides/normal/normal_%EC%9D%BC%EB%B0%98%EA%B0%80%EC%9D%B4%EB%93%9C_%EB%B0%B1%EC%A0%9C%EB%AC%B8%ED%99%94%EB%8B%A8%EC%A7%80_all_zh.mp3',
        NULL,
        v_script_zh
    );
END $$;

COMMIT;

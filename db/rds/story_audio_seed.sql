-- TimeTrip final story/audio seed generated from the provided audio guide script folders.
-- Source: /Users/munchaerin/Downloads/drive-download-20260816T155906Z-1-001/오디오 가이드 스크립트
--
-- IMPORTANT
-- 1. This is final seed data from the provided files only.
-- 2. Existing test story/audio data is removed before inserting this seed.
-- 3. TRUNCATE story CASCADE also removes dependent test rows such as collection_item, user_collection, selfie_photo, timeslip_photo, etc.
-- 4. The folder contains script txt files only. audio_file.file_path uses TODO_AUDIO_URL placeholders; replace them with real S3/CDN audio URLs before audio playback QA.

BEGIN;

-- Remove old/test data connected to stories, then rebuild from final scripts.
TRUNCATE TABLE story RESTART IDENTITY CASCADE;

INSERT INTO story (id, spot_id, story_type, start_month, end_month, title_ko, title_en, title_ja, title_zh, content_ko, content_en, content_ja, content_zh) VALUES
(1, 8, 'NORMAL', NULL, NULL, '무량사(부여) 일반 가이드', NULL, NULL, NULL, '[장소] 무량사 (충청남도 부여군 외산면 만수산)
[유형] 일반 오디오 가이드

만수산(萬壽山). 만 년을 누린다는 뜻의 산 이름입니다.
그 남쪽 계곡 깊은 곳에 무량사(無量寺)가 있습니다.
무량(無量)은 헤아릴 수 없다는 뜻입니다.
헤아릴 수 없는 세월을 품은 산속의 절.
무량사라는 이름은 그 자체로 이 사찰의 성격을 말해줍니다.

무량사의 창건은 신라 말 범일국사(梵日國師, 810~889)가 세웠다는 설이 전합니다.
통일신라 말 고승 무염대사(無染大師, 801~888)가 이 절에 머물렀다는 기록이 있고,
경내에서 출토된 기와 중에는 971년, 1045년, 1056년 등 고려 초기의 연대가 새겨진 것들이 있어
고려 초에 세 차례 이상 크게 중수되었음을 알 수 있습니다.

무량사가 역사에서 특별히 기억되는 이유 중 하나는
조선의 천재 문인 김시습(金時習, 1435~1493)과의 인연입니다.
생육신 중 한 명인 김시습은 세조의 왕위 찬탈과 단종의 죽음에 충격을 받아
21세에 책을 불태우고 방랑의 길을 떠났습니다.
전국을 유랑하며 수많은 시를 남긴 그는 만년에 무량사로 들어와
59세의 나이로 이곳에서 생을 마감했습니다.
경내 영정각에는 그의 초상이 봉안되어 있으며,
이 초상화는 보물로 지정되어 현재 불교중앙박물관에 소장되어 있습니다.

임진왜란 때 무량사는 완전히 불타버렸습니다.
이후 승려 진묵(震默, 1562~1633)이 1624년부터 극락전을 시작으로
1636년 범종에 이르기까지 차례로 건물과 불상을 조성하며 사찰을 재건했습니다.

경내에 들어서면 가장 먼저 눈에 들어오는 것이 오층석탑입니다.
높이 7.5미터의 이 탑은 고려 초기에 만들어진 것으로 추정되며, 보물로 지정되어 있습니다.
백제 석탑의 양식을 이어받아 지붕돌이 두텁고 기단이 육중합니다.
탑을 해체할 때 1층 탑신 내부에서 금동아미타삼존불상이 발견되었는데,
이 불상들은 고려시대부터 조선시대에 걸쳐 조성된 것으로, 보물로 지정되어 있습니다.

탑 뒤에 자리한 극락전(極樂殿)은 무량사의 중심 법당입니다.
보물로 지정된 이 건물은 우리나라에서 흔치 않은 중층(重層) 구조입니다.
외관은 2층처럼 보이지만, 내부는 아래위층의 구분 없이 하나로 트여 있어
법당 안에 서면 높고 웅장한 공간이 펼쳐집니다.
1층은 정면 5칸, 측면 4칸이며, 기둥이 매우 높아 압도적인 위용을 자랑합니다.
이 구조는 건물의 격식과 위엄을 높이기 위한 것으로,
내부에는 보물로 지정된 소조아미타여래삼존좌상(塑造阿彌陀如來三尊坐像)이 봉안되어 있습니다.
흙으로 빚어 만든 이 삼존불은 1633년 진묵이 재건 당시 조성한 것입니다.

무량사는 보물급 문화재를 가장 많이 보유한 사찰 중 하나입니다.
오층석탑, 석등, 극락전, 미륵불괘불탱, 소조아미타여래삼존좌상, 삼전패에 이르기까지
경내 곳곳에 국가가 지정한 보물들이 자리하고 있습니다.

만수산의 고요함 속에, 이 사찰은 천 년이 넘는 세월 동안 이 자리를 지켜왔습니다.', '[Location] Muryangsa Temple, Mansuman Mountain, Oesan-myeon, Buyeo-gun, South Chungcheong Province
[Type] General Audio Guide

Mansuman — the name means "mountain of ten thousand years."
Nestled in a valley on its southern slope stands Muryangsa Temple.
Muryang means "immeasurable" or "beyond counting."
A temple of immeasurable time, in a mountain of ten thousand years —
the very name tells you what this place is.

Muryangsa is traditionally said to have been founded by the monk Beomil (810–889) in the late Silla period.
Records indicate that the venerable monk Muyeom (801–888) also resided here for a time.
Roof tiles excavated from the temple site bear dates of 971, 1045, and 1056,
indicating that the temple underwent major reconstructions at least three times during the early Goryeo period.

One of the most memorable figures in Muryangsa''s history is the scholar-monk Kim Sisup (1435–1493).
One of the "Six Martyred Subjects" of Joseon, Kim Sisup was so devastated by King Sejo''s usurpation of the throne
and the death of the young King Danjong that at the age of 21, he burned his books and set off to wander the country.
He traveled throughout Korea, writing poetry, and in his later years came to Muryangsa,
where he spent his final days and died at the age of 59.
His portrait is enshrined in the Yeongjeonggak Pavilion within the temple grounds,
and this portrait is designated a national treasure, currently housed at the Buddhist Central Museum.

During the Imjin War, Muryangsa was completely destroyed by fire.
The monk Jinmuk (1562–1633) undertook its reconstruction, beginning with the Geungnakjeon Hall in 1624
and continuing through the casting of the temple bell in 1636.

The first thing to catch the eye upon entering the temple grounds is the Five-Story Stone Pagoda.
Standing 7.5 meters tall, this pagoda is believed to date from the early Goryeo period and is designated a national treasure.
It carries on the tradition of Baekje stone pagoda architecture, with thick roof stones and a heavy base.
When the pagoda was dismantled for repairs, a gilt-bronze Amitabha Buddha triad was discovered inside the first story —
a collection spanning the Goryeo and Joseon periods, also designated a national treasure.

Behind the pagoda stands the Geungnakjeon Hall — the main worship hall of Muryangsa.
Designated a national treasure, this building is a rare example of a multi-story Buddhist hall in Korea.
Though it appears to be two stories from the outside, the interior is a single open space with no division between floors,
creating a soaring, grand impression when you step inside.
The ground floor spans five bays across the front and four bays on the sides,
supported by unusually tall columns.
Inside is enshrined the clay-sculpted Amitabha Buddha Triad — also a national treasure — created by Jinmuk in 1633.

Muryangsa is considered one of the temples with the greatest concentration of nationally designated cultural properties.
Its pagoda, stone lantern, main hall, hanging scroll painting of Mireuk Buddha,
clay Amitabha triad, and ceremonial tablets are all nationally designated treasures.

In the stillness of Mansuman Mountain, this temple has stood in this place for over a thousand years.', '[場所] 無量寺（忠清南道扶余郡外山面、万寿山）
[種別] 一般オーディオガイド

万寿山（マンスサン）——「万年の寿命を享ける山」という意味の山の名前です。
その南側の谷の奥深くに、無量寺があります。
「無量」とは、量り知れない、数えきれないという意味です。
量り知れない時を抱いた山の中の寺——
無量寺という名前は、それだけでこの寺の性格を語っています。

無量寺は、新羅末期の僧・梵日国師（810～889年）が創建したと伝えられています。
新羅末の高僧・無染大師（801～888年）がこの寺に滞在したという記録があり、
境内から出土した瓦には971年、1045年、1056年など高麗初期の年号が刻まれており、
高麗初期に少なくとも三回以上の大規模な修復が行われたことがわかります。

無量寺が歴史に特別に記憶される理由のひとつは、
朝鮮の天才文人・金時習（キム・シスプ、1435～1493年）との縁です。
「生六臣」のひとりである金時習は、世祖による王位簒奪と端宗の死に衝撃を受け、
21歳で書物を燃やし、放浪の旅に出ました。
全国を遍歴しながら数多くの詩を残した彼は、晩年に無量寺へと入り、
59歳でここで生涯を終えました。
境内の影帙閣には彼の肖像画が安置されており、
この肖像画は国宝に指定され、現在は仏教中央博物館に所蔵されています。

文禄・慶長の役（壬辰倭乱）の際、無量寺は完全に焼失しました。
その後、僧侶・震黙（チンムク、1562～1633年）が1624年に極楽殿を皮切りに、
1636年の梵鐘の鋳造に至るまで、建物や仏像を順次造営し、寺院を再建しました。

境内に入ると、まず目に入るのが五層石塔です。
高さ7.5メートルのこの塔は高麗初期に造られたと推定され、国宝に指定されています。
百済石塔の様式を受け継ぎ、屋根石が厚く、基壇が重厚です。
塔を解体修理した際、一層塔身の内部から金銅阿弥陀三尊仏像が発見されました。
高麗から朝鮮時代にまたがるこれらの仏像も、国宝に指定されています。

塔の後ろに位置する極楽殿は、無量寺の中心となる法堂です。
国宝に指定されたこの建物は、韓国では珍しい重層構造の仏殿です。
外観は二層に見えますが、内部は上下の区分なく一体として開放されており、
法堂の中に立つと、高く雄大な空間が広がります。
一層は正面五間、側面四間で、柱が非常に高く、圧倒的な威容を誇ります。
内部には国宝に指定された塑造阿弥陀如来三尊坐像が安置されており、
この三尊仏は1633年、震黙が再建した際に造られたものです。

無量寺は、国家指定の国宝・宝物を最も多く所蔵する寺院のひとつとされています。
五層石塔、石灯、極楽殿、弥勒仏掛仏幀、塑造阿弥陀三尊坐像、三殿牌に至るまで、
境内のあちこちに国家指定の宝物が鎮座しています。

万寿山の静寂の中、この寺院は千年を超える歳月をこの地で守り続けてきました。', '[地点] 无量寺（忠清南道扶余郡外山面万寿山）
[类型] 一般语音导览

万寿山——山名取"万年长寿"之意。
在其南侧山谷深处，坐落着无量寺。
"无量"意为无可估量、难以计数。
寺名本身，便道出了这座古刹的气度。

无量寺相传由新罗末期的范日国师（810～889年）创建。
据记载，新罗末高僧无染大师（801～888年）曾在此驻锡。
寺址出土的瓦片上，刻有971年、1045年、1056年等高丽初期的年号，
由此可知，高丽初期曾对寺院进行了至少三次大规模重修。

无量寺在历史上最广为人知的缘分，当属与朝鲜才子金时习（1435～1493年）的际遇。
金时习是"生六臣"之一。世祖篡夺王位、端宗蒙难的消息令他深受震动，
21岁时，他焚书出走，踏上漂泊之路。
他游历全国，留下大量诗篇，晚年入住无量寺，
并于59岁在此圆寂。
寺内影帧阁供奉有其画像，该画像被指定为国宝，现藏于佛教中央博物馆。

壬辰倭乱期间，无量寺付之一炬，化为废墟。
此后，僧人震默（1562～1633年）于1624年起，以极乐殿为首，
至1636年铸造梵钟，依次重建殿堂与佛像，完成了寺院的复兴。

步入寺内，首先映入眼帘的是五层石塔。
这座高7.5米的石塔推测建于高丽初期，被指定为国宝。
塔身承继百济石塔传统，塔顶石厚重，基坛雄浑。
维修拆解石塔时，在一层塔身内部发现了金铜阿弥陀三尊佛像，
这批佛像跨越高丽至朝鲜时代，同样被指定为国宝。

石塔后方的极乐殿，是无量寺的主殿。
这座被指定为国宝的建筑，是韩国极为罕见的重层佛殿。
外观呈两层，然而内部上下不设分隔，贯通为一体，
步入其中，眼前展现的是高阔雄浑的空间。
一层正面五间、侧面四间，柱子异常高挑，气势磅礴。
殿内供奉着同样被指定为国宝的泥塑阿弥陀如来三尊坐像，
这尊三尊佛是震默于1633年重建时所造。

无量寺被誉为拥有国宝级文物最多的寺院之一。
五层石塔、石灯、极乐殿、弥勒佛挂佛幀、泥塑阿弥陀三尊坐像、三殿牌——
寺内各处，珍藏着众多国家指定宝物。

在万寿山的幽静之中，这座寺院已在此矗立了逾千年。'),
(2, 9, 'NORMAL', NULL, NULL, '국립부여박물관 일반 가이드', NULL, NULL, NULL, '[장소] 국립부여박물관
[유형] 기본 오디오 가이드

국립부여박물관에 오신 것을 환영합니다.

이 박물관은 백제 사비 시대의 역사와 문화를 전문으로 보존하고 전시하는 곳입니다.
1929년 부여고적보존회 진열관으로 시작해, 1975년 국립박물관으로 승격되었으며,
1993년 현재의 자리에 새 건물을 짓고 개관했습니다.

전시실은 크게 네 개의 상설 전시관으로 구성되어 있습니다.
1전시관은 선사·고대 문화, 2전시관은 백제의 역사와 문화,
3전시관은 불교미술, 4전시관은 야외 전시로 이루어져 있습니다.

박물관의 대표 소장품은 국보 제287호 백제금동대향로입니다.
1993년 능산리 사지에서 출토된 이 향로는
높이 61.8센티미터, 무게 11.8킬로그램의 금동 향로로,
뚜껑에 봉황이 앉아 있고 74개의 산봉우리와 12명의 인물상,
5인의 악사가 악기를 연주하는 모습이 정교하게 새겨져 있습니다.
백제 공예 기술의 정수를 보여주는 유물로,
박물관을 찾는 많은 분들이 가장 먼저 찾는 작품입니다.

이 밖에도 국보로 지정된 부여 능산리사지 석조사리감,
백제의 생활·불교·군사 유물 3만여 점이 이곳에 소장되어 있습니다.

더 깊이 있는 관람을 원하신다면, 국립부여박물관 앱을 이용해 보세요.
전시 유물별 상세 오디오 해설을 언제든 들을 수 있어
박물관을 훨씬 풍부하게 즐기실 수 있습니다.
앱은 구글 플레이스토어와 애플 앱스토어에서 "국립부여박물관"으로 검색하시면 됩니다.

백제 1,400년의 역사가 담긴 이 공간에서 뜻깊은 시간 되시길 바랍니다.', '[Location] Buyeo National Museum
[Type] General Audio Guide

Welcome to the Buyeo National Museum.

This museum is dedicated to preserving and exhibiting the history and culture
of Baekje''s Sabi period — the era when Buyeo served as the royal capital of Baekje.
The museum traces its origins to 1929, when it opened as a display hall
for the Buyeo Historic Site Preservation Society.
It was elevated to the status of a national museum in 1975,
and moved to its current building in 1993.

The permanent exhibition is organized across four galleries.
Gallery 1 covers prehistoric and ancient culture.
Gallery 2 presents the history and culture of Baekje.
Gallery 3 is devoted to Buddhist art.
Gallery 4 features an outdoor exhibition area.

The museum''s most celebrated artifact is the Gilt-Bronze Incense Burner of Baekje —
National Treasure No. 287.
Unearthed at the Neungsan-ri Temple Site in 1993,
this incense burner stands 61.8 centimeters tall and weighs 11.8 kilograms.
A phoenix perches on its lid, surrounded by 74 mountain peaks,
12 human figures, and 5 musicians carved in extraordinary detail.
It is widely regarded as the pinnacle of Baekje craftsmanship,
and is the piece most visitors seek out first.

The museum also holds the Stone Sarira Casket from Neungsan-ri Temple Site —
another National Treasure — along with over 30,000 artifacts
spanning Baekje daily life, Buddhism, and military history.

For a deeper experience of the collection,
we recommend downloading the Buyeo National Museum app.
It provides detailed audio commentary for individual exhibits,
allowing you to explore the museum at your own pace with expert guidance.
Search "Buyeo National Museum" on the Google Play Store or Apple App Store.

We hope your visit brings Baekje''s 1,400 years of history vividly to life.', '[場所] 国立扶余博物館
[種別] 基本オーディオガイド

国立扶余博物館へようこそ。

この博物館は、百済の泗沘時代の歴史と文化を専門に保存・展示する施設です。
1929年、扶余古蹟保存会の陳列館として開館したのが始まりで、
1975年に国立博物館へと昇格し、
1993年に現在の建物に移転・開館しました。

常設展示は四つの展示室で構成されています。
第1展示室は先史・古代文化、第2展示室は百済の歴史と文化、
第3展示室は仏教美術、第4展示室は屋外展示です。

博物館を代表する所蔵品は、国宝第287号の百済金銅大香炉です。
1993年に陵山里寺址から出土したこの香炉は、
高さ61.8センチメートル、重さ11.8キログラムの金銅製です。
蓋には鳳凰が座り、74の山峰と12の人物像、
そして5人の楽師が楽器を演奏する姿が精巧に刻まれています。
百済の工芸技術の粋を示す遺物として、
多くの来館者がまず最初に訪れる展示品です。

このほか、国宝に指定された陵山里寺址石造舎利龕をはじめ、
百済の生活・仏教・軍事に関する遺物3万点以上がここに所蔵されています。

より深く展示をお楽しみいただくには、国立扶余博物館のアプリをぜひご活用ください。
各展示品の詳しいオーディオ解説をいつでも聞くことができ、
博物館をより豊かに体験していただけます。
Google PlayストアまたはApple App Storeで「国立扶余博物館」と検索してください。

百済の1,400年の歴史が息づくこの空間で、充実したひとときをお過ごしください。', '[地点] 国立扶余博物馆
[类型] 基本语音导览

欢迎来到国立扶余博物馆。

本博物馆专门致力于保存和展示百济泗沘时代的历史与文化。
博物馆的历史可追溯至1929年扶余古迹保存会的陈列馆，
1975年升格为国立博物馆，
1993年迁至现馆址，并以全新面貌重新开馆。

常设展览共分为四个展厅。
第一展厅展示先史与古代文化，第二展厅呈现百济的历史与文化，
第三展厅专题展示佛教美术，第四展厅为室外展览区。

本馆的镇馆之宝，是国宝第287号——百济金铜大香炉。
这件香炉于1993年在陵山里寺址出土，
高61.8厘米，重11.8公斤。
炉盖上伫立着一只凤凰，74座山峰、12位人物像，
以及5名演奏乐器的乐师，精雕细刻，令人叹为观止。
它是百济工艺技术巅峰的代表作，
也是众多参观者最先寻觅的展品。

此外，馆藏还包括同为国宝的陵山里寺址石造舍利龛，
以及涵盖百济生活、佛教、军事领域的三万余件珍贵文物。

如需更深入地了解馆藏，欢迎下载国立扶余博物馆官方应用程序。
该应用提供各件展品的详细语音解说，
让您随时随地享受专业导览服务，全面领略博物馆的魅力。
请在Google Play商店或Apple App Store中搜索"国立扶余博物馆"即可下载。

愿您在这片承载着百济一千四百年历史的空间里，度过充实而难忘的时光。'),
(3, 10, 'NORMAL', NULL, NULL, '서동요테마파크 일반 가이드', NULL, NULL, NULL, '[장소] 서동요 테마파크
[유형] 기본 오디오 가이드

서동요 테마파크에 오신 것을 환영합니다.

이곳은 충청남도 부여군 충화면 천등산 자락에 자리한 역사 테마파크입니다.
2005년 SBS 드라마 〈서동요〉의 촬영을 위해 조성된 오픈세트장이
드라마 종영 후 관광지로 개방되었으며,
약 1만 평의 대지에 백제 시대의 풍경이 재현되어 있습니다.

테마파크의 이름이 된 서동요(薯童謠)는
고려시대 승려 일연이 쓴 《삼국유사》에 전해지는 향가입니다.
백제의 서동, 훗날의 무왕이 신라 진평왕의 딸 선화공주를 얻기 위해
아이들에게 지어 부르게 한 노래로,
현존하는 향가 중 가장 오래된 형태인 4구체 향가입니다.

경내에는 백제 왕궁, 왕궁 마을, 백제의 학문·과학 연구기관이었던 태학사,
저잣거리, 하늘재 등 다양한 공간이 조성되어 있어
백제 시대 왕실과 백성의 생활을 생생하게 체험할 수 있습니다.
〈태왕사신기〉, 〈계백〉, 〈육룡이 나르샤〉, 〈달의 연인-보보경심 려〉 등
수많은 사극의 촬영지로도 활용된 곳입니다.

이곳을 더 재미있게 즐기고 싶으시다면,
현장에 상주하고 계시는 문화관광해설사의 해설을 꼭 들어보시길 권합니다.
백제의 역사와 서동 설화, 촬영지 뒷이야기까지
생생하고 흥미로운 이야기를 직접 들으실 수 있습니다.
해설사 운영 시간과 집결 장소는 매표소 안내판에서 확인하실 수 있습니다.

1,400년 전 이 땅을 살았던 사람들의 이야기 속으로, 지금 들어가 보시겠습니까.', '[Location] Seodongyo Theme Park, Chunghwa-myeon, Buyeo-gun, South Chungcheong Province
[Type] General Audio Guide

Welcome to Seodongyo Theme Park.

Located at the foot of Cheongdeungsan Mountain in Buyeo,
this historical theme park was originally built as an open film set
for the 2005 SBS drama Seodongyo.
After the drama concluded, it was opened to the public as a tourist destination.
The park covers approximately 33,000 square meters and recreates the world of Baekje.

The park takes its name from Seodongyo — the Song of Seodong —
a hyangga folk song preserved in the Samguk Yusa, compiled by the monk Ilyeon during the Goryeo period.
The song was said to have been composed by Seodong, the young man who would become King Mu of Baekje,
as a scheme to win the heart of Seonhwa, the third princess of Silla''s King Jinpyeong.
It is considered one of the oldest surviving hyangga in Korean literary history.

The park includes a Baekje royal palace, a palace village,
the Taeaksa — Baekje''s center for scholarship and science —
a traditional marketplace, and Haneuliae Gate, among other spaces.
Together they bring to life the world of both the royal court and ordinary people of Baekje.
The site has also served as a filming location for numerous historical dramas,
including Taewang Sasingi, Gyebaek, Six Flying Dragons, and Moon Lovers: Scarlet Heart Ryeo.

To get the most out of your visit,
we highly recommend joining a tour with one of our resident cultural heritage interpreters.
They are on-site throughout the day and offer guided commentary
on the history of Baekje, the legend of Seodong, and behind-the-scenes stories from the dramas filmed here.
Please check the information board near the ticket office for tour times and meeting points.

Step inside — and step back 1,400 years into the world of Baekje.', '[場所] 薯童謡テーマパーク（忠清南道扶余郡忠和面、天登山の麓）
[種別] 基本オーディオガイド

薯童謡テーマパークへようこそ。

このテーマパークは、忠清南道扶余郡忠和面の天登山の麓に位置しています。
2005年のSBSドラマ「薯童謡」の撮影のために造られたオープンセット場が、
ドラマ終了後に観光地として一般公開されたものです。
約33,000平方メートルの敷地に、百済時代の風景が再現されています。

テーマパークの名前の由来となった薯童謡は、
高麗時代の僧・一然が著した『三国遺事』に伝わる郷歌です。
百済の薯童——後の武王——が、新羅の真平王の娘・善花公主を娶るために
子供たちに歌わせたとされるこの歌は、
現存する郷歌の中で最も古い形式とされる四句体の歌です。

園内には百済の王宮、王宮の村、百済の学術・科学研究機関であった太学寺、
市場通り、天の関など様々な空間が再現されており、
百済時代の王室と庶民の生活をリアルに体感することができます。
また「太王四神記」「階伯」「六龍が飛ぶ」「麗〈レイ〉～花萌ゆる8人の皇子たち〜」など、
数多くの時代劇の撮影地としても活用された場所です。

より楽しく充実した体験をお求めの方には、
現地に常駐している文化観光解説員のガイドをぜひお聞きください。
百済の歴史、薯童伝説、そしてドラマ撮影にまつわる裏話など、
生き生きとした解説を直接聞くことができます。
解説員の案内時間と集合場所は、チケット売り場付近の案内板でご確認ください。

さあ、1,400年前の百済の世界へ、踏み出してみましょう。', '[地点] 薯童谣主题公园（忠清南道扶余郡忠和面天登山麓）
[类型] 基本语音导览

欢迎来到薯童谣主题公园。

本主题公园位于忠清南道扶余郡忠和面天登山山脚，
最初是为2005年SBS电视剧《薯童谣》的拍摄而建造的影视外景基地。
剧集播出结束后，对外开放为观光胜地。
公园占地约三万三千平方米，重现了百济时代的历史风貌。

公园以"薯童谣"命名。薯童谣是一首乡歌，
收录于高丽时代僧人一然所著的《三国遗事》之中。
相传，这首歌由薯童——即后来的百济武王——所创作，
目的是让孩子们传唱，以赢得新罗真平王之女善花公主的芳心。
它是现存乡歌中最古老的四句体形式之一。

园内建有百济王宫、王宫村落、百济学术与科学研究机构太学寺、
集市街道、天际关等多种历史场景，
生动再现了百济时代王室与百姓的生活风貌。
此外，《太王四神记》《阶伯》《六龙飞天》《月的恋人——步步惊心丽》
等众多古装剧也曾在此取景拍摄。

若想更加深入、有趣地游览本公园，
强烈建议您参加现场常驻文化观光解说员的导览讲解。
解说员将以生动有趣的方式，
为您讲述百济历史、薯童传说以及拍摄地幕后的精彩故事。
导览时间及集合地点，请参阅售票处附近的公告栏。

现在，就让我们一起踏入一千四百年前百济的世界吧。'),
(4, 1, 'SPECIAL', 1, 2, '왕실의례, 사찰 창건', NULL, NULL, NULL, '632년, 봄이 오기 전 정월의 사비 도성. 부소산 자락, 지금의 관북리 일대에 자리했던 백제 왕궁에서 특별한 의식이 열렸다. 무왕이 즉위한 지 서른세 해째 되던 해, 왕실은 다음 대를 이을 후계자를 세상에 공표할 준비를 하고 있었다.

《삼국사기》 백제본기는 이날을 이렇게 전한다. "무왕 33년 봄 정월, 원자 의자를 태자로 삼았다." 무왕의 맏아들 의자가 마침내 다음 왕위를 이을 태자로 책봉되는 순간이었다. 백제 왕실에게 태자 책봉은 단순한 자리 세움이 아니라, 나라의 안정과 미래를 대내외에 선포하는 국가적 의례였다.

신하들은 그를 남다르게 여겼다. 부모를 효로 섬기고 형제와 우애가 깊어, 사람들은 그를 중국 춘추시대 공자의 제자로 효행의 상징이었던 증자에 빗대어 ''해동증자''라 불렀다. 바다 건너 동쪽 땅의 증자라는 뜻이니, 한 인물에게 이보다 더한 칭송은 없었을 것이다.

관북리 일대의 발굴 조사는 이 왕궁의 규모를 짐작하게 한다. 대형 건물터와 연못, 우물과 배수 시설, 그리고 연꽃무늬 기와 조각들이 천 년이 넘는 시간을 뚫고 땅속에서 모습을 드러냈다. 백제 사비 시기 왕궁의 위엄이 고스란히 담긴 흔적들이다. 부소산성은 바로 이 왕궁을 등지고 감싸안은 배후 산성으로, 유사시 왕실을 지키는 최후의 보루이자, 왕궁의 위엄을 뒷받침하는 방어의 축이었다.

그러나 이날 태자 책봉식에 참석한 그 누구도 알지 못했다. 해동증자라 칭송받던 이 젊은 태자가, 아홉 해 뒤 백제의 스물여덟 번째 왕위에 올라 의자왕이 되고, 다시 스무 해가 채 지나지 않아 나당연합군 앞에서 삼백 년 사비 백제의 마지막 문을 닫게 되리라는 것을. 효심 깊은 태자로 기억되던 그 이름은, 훗날 한 왕조의 마지막 왕이라는 이름과 함께 역사에 남게 된다.', 'In the first month of the year 632, before spring had fully arrived, a solemn ceremony took place within the royal palace of Sabi, believed to have stood at the foot of Mount Busosan, in what is now known as the Gwanbuk-ri site.

The Samguk Sagi, Korea''s oldest surviving history, records the moment plainly: in the thirty-third year of King Mu''s reign, in the first month of spring, his eldest son Uija was named crown prince. The heir to the Baekje throne had finally been formally invested.

Officials at court regarded him with unusual esteem. He served his parents with devotion and treated his siblings with such warmth that people began calling him Haedong Jeungja, the Zengzi of the Eastern Sea, likening him to the ancient Chinese disciple of Confucius revered above all for filial piety. Few titles carried greater honor.

Excavations at the Gwanbuk-ri site have revealed the scale of the palace where this ceremony likely unfolded: the foundations of large halls, a pond, wells, drainage channels, and fragments of lotus-patterned roof tiles, buried for over a thousand years before returning to light. These remains speak to the dignity of the Baekje royal court during its Sabi period. Rising just behind the palace grounds, Busosanseong fortress stood as the final defensive stronghold meant to protect the royal family in times of crisis.

Yet no one gathered for the investiture that day could have known what lay ahead. The young crown prince, praised as a paragon of filial devotion, would ascend the throne nine years later as King Uija, the twenty-eighth ruler of Baekje. And not two decades after that, he would preside over the fall of the kingdom, as the allied forces of Silla and Tang brought nearly three centuries of Sabi-era Baekje to its final close.', '632年正月、春の訪れを待つ泗沘の都城内、王宮で厳かな儀式が執り行われた。扶蘇山のふもと、現在の官北里遺跡一帯に位置していたとされる、百済の王宮でのことである。この年は武王の治世三十三年目にあたり、王室は次代の王位継承者を国内外に公表しようとしていた。

『三国史記』はこの瞬間をこう伝えている。「武王三十三年春正月、元子義慈を太子と為す」。武王の長子である義慈が、ついに次の王位を継ぐ太子として正式に冊封された瞬間であった。百済王室にとって太子の冊封は、単なる地位の任命ではなく、国家の安定と未来を内外に示す重要な国家儀礼でもあった。

臣下たちは彼を格別な存在として仰いだ。両親には孝を尽くし、兄弟とは深い友愛で結ばれていたことから、人々は彼を「海東曾子」と呼んだ。孔子の弟子であり、孝行の象徴とされた曾子になぞらえた、この上ない称賛であった。

官北里一帯の発掘調査は、この王宮の規模を今に伝えている。大型建物跡や池、井戸や排水施設、そして千年以上の時を経て姿を現した蓮華文の瓦の破片。これらは百済泗沘時代の王室の威厳を物語る痕跡である。扶蘇山城はこの王宮を背後から抱くようにそびえ、有事の際に王室を守る最後の砦であり、王宮の威厳を支える防御の要でもあった。

しかし、この日の冊封の儀に列した誰ひとりとして知る由もなかった。海東曾子と称えられたこの若き太子が、九年後に百済第二十八代の王、義慈王として即位し、それから二十年に満たぬうちに、新羅と唐の連合軍を前にして、三百年近く続いた泗沘百済の最後の扉を閉じることになろうとは。孝心篤い太子として語り継がれたその名は、やがて一つの王朝の最後の王という名とともに、歴史に刻まれることになる。', '632年正月,春意未至,泗沘都城内,一场庄重的仪式在王宫中举行。据推测,这座王宫就坐落在扶苏山脚下,即今日的官北里遗址一带。这一年,恰逢武王在位第三十三个年头,王室正准备向国内外公开宣告下一代王位继承人的人选。

《三国史记》如此记载这一时刻:"武王三十三年春正月,立元子义慈为太子。"武王的长子义慈,终于被正式册封为太子,成为百济王位的继承人。对百济王室而言,册立太子从来不只是确定一个身份,更是向全国宣示国家稳定与未来方向的重要国事。

朝臣们对他格外敬重。他孝顺父母,与兄弟友爱,时人因此称他为"海东曾子",将他比作中国古代孔子门下以孝行著称的曾子。这样的美誉,对当时的任何一位王室成员而言,都可谓无以复加。

官北里遗址的发掘调查,让人得以想见这座王宫昔日的规模:大型建筑基址、池塘、水井、排水设施,以及深埋地下千余年后重见天日的莲花纹瓦当碎片,一一诉说着百济泗沘时期王室的威仪。扶苏山城就矗立在王宫背后,如臂膀般环抱着这座宫殿,是危急时刻守卫王室的最后屏障,也是支撑王宫威严的防御中枢。

然而,那日出席册封仪式的所有人,都不曾料到:这位被誉为孝道典范的年轻太子,九年后即位,成为百济第二十八代君主义慈王。而不到二十年后,他将亲眼见证新罗与唐朝联军攻破国都,为延续近三百年的泗沘百济画上终章。那个曾以孝心闻名的太子之名,终究还是与一个王朝最后的君主之名,一同留在了历史之中。'),
(5, 3, 'SPECIAL', 1, 2, '왕실의례, 사찰 창건', NULL, NULL, NULL, '600년 정월, 새해 첫 달의 사비 도성. 왕위에 오른 지 채 두 해가 되지 않은 법왕은, 즉위 원년 겨울 이미 나라 안에 살생을 금하라는 영을 내린 터였다. 백성이 기르던 매와 새매를 놓아주게 하고, 사냥과 고기잡이 도구들을 거두어 불태우게 했던 그 결단은, 새해가 밝자 더 큰 걸음으로 이어졌다.

《삼국사기》 백제본기는 이렇게 전한다. "법왕 2년 봄 정월, 왕흥사를 창건하고 승려 삼십 인의 출가를 허락하였다." 절 하나를 세우고 서른 명의 출가를 허하는 일이 어찌하여 정사에 기록될 만큼 중대한 사건이었을까. 그것은 단순한 불사가 아니라, 불교의 가르침으로 왕권의 정통성을 세우려 한 국가적 결단이었다.

사비 도성 한복판, 지금 오층석탑이 서 있는 절터 또한 이 시기 백제가 불교국가로서의 위엄을 갖추어가던 흐름 속에 자리했다. 강당터와 중문터, 가지런히 놓인 탑과 금당의 자리는 훗날 발굴을 통해 하나하나 확인되었고, 왕실이 후원한 사찰들이 도성 곳곳에 세워졌던 그 시대의 모습을 오늘에 전한다.

그러나 법왕의 치세는 길지 않았다. 왕흥사의 완공을 보지 못한 채 세상을 떠났고, 뒤를 이은 무왕이 삼십여 년 뒤에야 그 절을 마침내 완성시켰다. 새해 첫 달, 불교로 나라의 기틀을 다지려던 한 왕의 결단은 이렇듯 다음 세대로 이어져, 오늘날까지 남은 사비 도성의 사찰터마다 조용히 새겨져 있다.', 'In the first month of the year 600, at the start of a new year in the capital of Sabi, King Beop had reigned for barely two years. Already in the winter of his first year on the throne, he had issued an order banning the taking of life, commanding that hawks and sparrowhawks kept by his people be released, and that hunting and fishing tools be gathered and burned. When the new year arrived, that resolve carried forward into an even bolder step.

The Samguk Sagi records it plainly: in the second year of King Beop, in the first month of spring, he founded Wangheungsa Temple and permitted thirty men to become monks. Why would founding a single temple and ordaining thirty monks be significant enough to enter the official chronicles? Because this was no ordinary act of religious devotion. It was a deliberate state decision to root royal authority in the teachings of Buddhism.

At the heart of Sabi, the temple site where the five-story stone pagoda now stands belonged to this same current, as Baekje worked to present itself as a nation defined by Buddhist dignity. Later excavations traced the foundations of its lecture hall, its middle gate, and the carefully aligned positions of pagoda and main hall, preserving to this day the pattern of royally sponsored temples that once rose across the capital.

Yet King Beop''s reign proved short. He died before Wangheungsa was ever completed, and it fell to his successor, King Mu, to finish the temple more than thirty years later. The resolve of a king who sought to found his nation on Buddhist teaching in the first month of a new year carried forward into the next generation, quietly inscribed, even now, in every temple site that remains across the old capital of Sabi.', '600年正月、新年を迎えた泗沘の都城。この時、法王が即位してからまだ二年に満たなかった。即位元年の冬にはすでに、国中に殺生を禁じる令を下していた。民が飼っていた鷹や隼を放たせ、狩猟や漁労の道具を集めて焼かせたのである。新年を迎えると、その決意はさらに大きな一歩へと進んだ。

『三国史記』はこう記している。「法王二年春正月、王興寺を創建し、僧三十人の出家を許す」。一つの寺を建て、三十人の出家を許すことが、なぜ正史に記されるほど重大な出来事だったのか。それは単なる仏事ではなく、仏教の教えによって王権の正統性を確立しようとする国家的な決断だったからである。

泗沘都城の中心、現在五層石塔が立つこの寺址もまた、百済が仏教国家としての威厳を整えていったこの時代の潮流の中に位置していた。講堂跡や中門跡、塔と金堂が整然と配置された跡地は、後の発掘調査によって一つひとつ確認され、王室が後援した寺院が都城の各地に建てられていた当時の姿を、今に伝えている。

しかし法王の治世は長くは続かなかった。王興寺の完成を見ることなくこの世を去り、後を継いだ武王が三十余年の歳月を経てようやくこの寺を完成させた。新年正月、仏教によって国の礎を築こうとした一人の王の決意は、こうして次の世代へと受け継がれ、今なお泗沘の故都に残る寺址の一つひとつに、静かに刻まれている。', '600年正月,新年伊始的泗沘都城。此时法王即位尚不满两年,早在即位元年冬季,他便已下令在全国禁止杀生,命百姓放生所养的鹰隼,收缴并焚毁狩猎与捕鱼用具。新年伊始,这份决心迈出了更大的一步。

《三国史记》如此记载:"法王二年春正月,创立王兴寺,度僧三十人。"建一座寺院、剃度三十名僧人,为何会被郑重记入正史?因为这绝非一般的佛事,而是一项试图以佛教教义确立王权正统的国家决断。

泗沘都城中心,如今五层石塔矗立的这处寺址,同样处在这一时期百济致力于树立佛教国家威仪的潮流之中。讲堂遗址、中门遗址,以及塔与金堂整齐排列的位置,后经发掘逐一确认,将那个王室在都城各处兴建佛寺的时代面貌,留存至今。

然而法王在位时间并不长。他未能亲眼见到王兴寺竣工便离开人世,直到三十余年后,继位的武王才最终将这座寺院建成。那位试图在新年正月以佛教奠定国家根基的君王,他的决心就这样传递给了下一代,静静镌刻在如今仍留存于泗沘故都各处的寺址之中。'),
(6, 6, 'SPECIAL', 1, 2, '왕실의례, 사찰 창건', NULL, NULL, NULL, '634년, 무왕 35년의 봄. 사비 도성 남쪽 궁궐 곁에서는 큰 공사가 한창이었다. 《삼국사기》 백제본기는 이날의 역사를 이렇게 전한다. "궁궐 남쪽에 못을 파고, 이십여 리 밖에서 물을 끌어들였다. 못 언덕에는 버드나무를 심고, 물 가운데에는 섬을 쌓아 방장선산을 본떴다." 방장산은 신선이 산다고 믿었던 전설의 산, 그 신선의 세계를 백제의 궁궐 남쪽에 옮겨 놓으려 한 것이다.

물을 끌어오고 언덕을 다듬어 버드나무를 심는 조경 기술, 못 가운데 섬을 쌓아 올리는 축조 기술은 당대 백제 왕실이 지닌 안목과 역량을 보여준다. 다섯 해 뒤인 무왕 39년, 왕은 이 못에 배를 띄우고 빈어들과 노닐었다는 기록도 함께 전해진다. 신선의 산을 곁에 두고 뱃놀이를 즐기던 왕실의 풍류가 눈앞에 그려지는 대목이다.

이 못가에서는 왕실의 화려함과는 다른 흔적도 함께 발견되었다. 발굴 조사에서 나온 목간에는 ''서부후항''이라는 글자와 함께 사람들의 이름, 토지와 관련된 기록이 남아 있었다. 궁궐과 맞닿은 이 일대가 왕실의 정원이자 동시에 백성들이 호적에 이름을 올리고 살아가던 행정 구역이었음을, 작은 나무 조각 하나가 오늘에 전해준다.

신선의 산을 본떠 쌓은 섬과, 이름 없는 백성의 자취를 새긴 목간. 화려한 왕실 정원 아래에는 이렇듯 한 시대를 살아간 사람들의 서로 다른 삶이 함께 겹쳐 있었다.', 'In the spring of 634, the thirty-fifth year of King Mu''s reign, a major construction project was underway beside the palace at the southern edge of the Sabi capital. The Samguk Sagi records the moment this way: "A pond was dug south of the palace, and water was drawn in from more than twenty ri away. Willows were planted along its banks, and an island was built at its center, modeled after Mount Fangzhang." Fangzhang was one of the legendary mountains believed to be home to immortals, and here Baekje sought to recreate that immortal realm beside its own royal palace.

The techniques required, drawing water across a distance, shaping the banks and planting willows, and building an island in the middle of the water, reveal the sophistication of Baekje''s royal landscaping at the time. Five years later, in the thirty-ninth year of King Mu''s reign, records tell of the king sailing a boat on this very pond with his consorts, a scene of royal leisure enjoyed beside a mountain built in the image of paradise.

Alongside this royal splendor, another kind of trace was found at the pond''s edge. Wooden tablets recovered during excavation bear the characters for "Seobu Huhang," a district name, along with people''s names and records concerning land. They reveal that the area bordering the palace was not only a royal garden but also an administrative district where ordinary residents were registered and lived out their lives, a fact preserved today on a small strip of wood.

An island shaped after a mountain of immortals, and a wooden tablet inscribed with the traces of nameless residents. Beneath the splendor of a royal garden, the very different lives of the people who once shared this era lie quietly layered together.', '634年、武王三十五年の春。泗沘の都、宮殿の南側では大規模な工事が行われていた。『三国史記』はこの時のことをこう伝えている。「宮殿の南に池を穿ち、二十余里の彼方より水を引いた。岸には柳を植え、水中には島を築いて方丈仙山になぞらえた」。方丈とは仙人が住むと信じられた伝説の山であり、百済はその仙境を、自らの宮殿の南に再現しようとしたのである。

二十余里も水を引き、岸を整えて柳を植え、水中に島を築き上げるという造園技術は、当時の百済王室が備えていた見識と力量を物語っている。それから五年後の武王三十九年、王がこの池に舟を浮かべ、嬪御たちと共に遊んだという記録も伝えられている。仙人の山を傍らに、舟遊びに興じる王室の風雅な様子が目に浮かぶ場面である。

この池のほとりでは、王室の華やかさとは異なる痕跡も見つかっている。発掘調査で出土した木簡には、「西部後巷」という文字とともに、人々の名前や土地に関する記録が残されていた。宮殿と接するこの一帯が、王室の庭園であると同時に、人々が戸籍に名を連ね暮らしていた行政区域でもあったことを、一枚の小さな木片が今に伝えている。

仙人の山になぞらえて築かれた島と、名もなき人々の痕跡を刻んだ木簡。華麗な王室庭園の下には、こうして同じ時代を生きた人々の異なる暮らしが、静かに重なり合っている。', '634年,武王三十五年的春天,泗沘都城南侧宫殿旁边,一项浩大的工程正在进行。《三国史记》如此记载这一时刻:"穿宫南池,引水二十余里。四岸植以杨柳,水中筑岛屿,拟方丈仙山。"方丈乃传说中神仙居住的仙山,百济正是要将这一仙境,移植到自己宫殿的南面。

引水二十余里、修整堤岸种植杨柳、于水中筑岛的营造技术,展现出当时百济王室不凡的眼光与实力。五年后,即武王三十九年,史书又记载国王曾与嫔御在此池泛舟游乐。神仙之山近在咫尺,王室泛舟游赏的风雅场景由此浮现眼前。

在这片池畔,人们还发现了与王室华美截然不同的痕迹。发掘出土的木简上,刻有"西部后巷"字样,以及人名与土地相关的记录。这说明与宫殿毗邻的这一带,既是王室的园林,也是百姓登记户籍、安身立命的行政区域,这一事实,如今由一枚小小的木片默默传述。

一座仿神仙之山而筑的岛屿,一枚刻有无名百姓痕迹的木简。华美的王室园林之下,同一时代里那些截然不同的人生,就这样悄然重叠在一起。'),
(7, 7, 'SPECIAL', 1, 2, '왕실의례, 사찰 창건', NULL, NULL, NULL, '새해가 밝으면, 사비 도성 백마강 기슭의 한 바위 위에서는 나라의 운명을 가르는 특별한 의식이 치러졌다고 전해진다. 다음 재상을 세워야 할 때, 왕은 손수 그 자리를 정하지 않았다. 대신 하늘의 뜻에 그 결정을 맡겼다.

《삼국유사》 남부여조는 이 자리를 이렇게 전한다. "호암사에 정사암이라는 바위가 있다. 나라에서 재상을 뽑으려 할 때, 후보자 서너 명의 이름을 써서 봉함한 뒤 이 바위 위에 두었다. 얼마 후 가져다 보아, 이름 위에 도장 찍힌 자국이 있는 사람을 재상으로 삼았다. 이런 까닭에 정사암이라 불렀다." 왕이라 해도 함부로 뒤집을 수 없는, 하늘이 내린 것으로 여겨진 결정이었다.

백마강을 굽어보는 이 바위, 지금의 천정대에는 ''천정대(天政臺)''라는 세 글자가 새겨져 있다. 훗날 사람들이 이곳을 정사암이 있던 자리로 여겨 남긴 각자로, 하늘의 정치가 이루어지던 곳이라는 뜻을 담았다. 천 년이 넘는 세월 강바람을 맞으며 바위에 새겨진 이 글자는, 오늘날까지 그날의 의식을 말없이 증언하고 있다.

왕조차 함부로 손댈 수 없었던 이 재상 선출의 절차는, 절대 권력조차 하늘의 뜻 앞에 겸손해야 했던 백제 정치의 한 단면을 보여준다. 백마강 물결은 그때나 지금이나 같은 자리를 흐르고, 바위에 새겨진 세 글자만이 그 시절의 무게를 오늘도 조용히 지키고 있다.', 'At the start of each new year, a special ritual said to have decided the fate of the nation was held upon a rock along the banks of the Baekma River in the capital of Sabi. When a new chief minister needed to be chosen, the king did not select him alone. Instead, the decision was entrusted to the will of heaven.

The Samguk Yusa records the site this way: "At Hoamsa Temple stands a rock called Jeongsaam. When the kingdom sought to choose its chief minister, the names of three or four candidates were written down, sealed, and placed atop this rock. After some time, they were retrieved, and whoever''s name bore the mark of a seal was appointed chief minister. For this reason the rock was called Jeongsaam." Even a king could not overturn a decision regarded as heaven-sent.

Overlooking the Baekma River, this rock, known today as Cheonjeongdae, bears three carved characters reading Cheonjeongdae, meaning heaven''s terrace of governance. Later generations, believing this to be the site of Jeongsaam, carved the inscription to mark it as the place where heaven''s politics once took shape. For over a thousand years, weathered by the river wind, these carved characters have silently borne witness to that ritual.

This process of selecting a chief minister, one that even a king could not tamper with, reveals a facet of Baekje''s political philosophy, in which absolute power still had to bow before the will of heaven. The waters of the Baekma River flow past the same spot now as they did then, and the three carved characters on the rock quietly guard the weight of that era to this day.', '新年を迎えるたび、泗沘の都、白馬江のほとりに立つ一つの岩の上で、国の行く末を決める特別な儀式が行われていたと伝えられている。新たな宰相を立てねばならぬとき、王が独断でその座を決めることはなかった。代わりに、その決定は天の意志に委ねられた。

『三国遺事』南扶余条はこの場所をこう伝えている。「虎巌寺に政事巌という岩がある。国が宰相を選ぼうとするとき、候補者三、四人の名を書いて封じ、この岩の上に置いた。しばらくして取り出して見ると、名の上に印の跡がある者を宰相に立てた。これゆえに政事巌と呼んだ」。王であっても容易に覆すことのできぬ、天が下したものとされる決定であった。

白馬江を見下ろすこの岩、今日の天政台には、「天政台」という三文字が刻まれている。天が政をなす台という意味である。後世の人々がこの地を政事巌の跡と見なし、天の政が行われた場所であるという意味を込めて刻んだ文字である。千年を超える歳月、川風に晒されながら岩に刻まれたこの文字は、今日もなおその日の儀式を静かに物語っている。

王ですら容易に手を加えることのできなかったこの宰相選出の手続きは、絶対的な権力もまた天の意志の前では謙虚であらねばならなかった、百済政治の一面を今に伝えている。白馬江の流れは、あの日も今日も変わらぬ場所を流れ続け、岩に刻まれた三文字だけが、あの時代の重みを今も静かに守り続けている。', '每逢新年伊始,泗沘都城白马江畔的一块岩石之上,据传都会举行一场决定国运的特殊仪式。每当需要立新宰相之时,国王并不独自决定人选,而是将这一决断交托于上天的旨意。

《三国遗事》南扶余条如此记载此地:"虎岩寺有一块名为政事岩的岩石。国家欲选宰相时,将三四名候选人的姓名写下密封,置于岩石之上。过些时日取来查看,姓名上留有印记者,便立为宰相。因此称之为政事岩。"这是一种即便是国王也不能随意推翻的、被视为上天所赐的决定。

俯瞰白马江的这块岩石,即今日的天政台,上面刻有"天政台"三个字,意为上天施政之台。这是后人认定此处即为政事岩旧址而留下的刻字,寓意上天的政治曾在此地成就。历经千余年江风的吹拂,这三个刻在岩石上的字,至今仍无声地见证着当年的仪式。

这种连国王都不能随意干预的宰相选拔程序,展现出百济政治的一面:即便是至高无上的权力,也须在上天的旨意面前保持谦卑。白马江的江水,今日仍如往昔一般流淌在同一处,而岩石上的三个刻字,至今仍静静守护着那个时代的分量。'),
(8, 8, 'SPECIAL', 1, 2, '왕실의례, 사찰 창건', NULL, NULL, NULL, '겨울이 끝나갈 무렵, 만수산 자락 무량사에는 이른 새벽부터 등불이 밝혀지고 승려들의 불경 외는 소리가 골짜기를 타고 울려 퍼졌다고 전해진다. 한 해를 마무리하며 나라의 평안과 왕도의 안녕을 기원하기 위해 왕실 사람들이 이 절을 찾았다는 이야기다. 국가의 안녕을 사찰에서 기원하는 일은 고려와 조선 왕실에 이르기까지 오랫동안 이어져 온 전통이었다.

무량사 오층석탑은 중량감 넘치는 형태미를 자랑하는 고려 전기의 석탑으로, 오랜 세월 이 절의 중심을 지켜왔다. 그런데 이 탑이 품고 있던 또 하나의 비밀은 뜻밖의 순간에 세상에 드러났다. 1971년 8월, 탑을 해체하고 수리하는 과정에서 탑 속에 봉안되어 있던 불상들이 발견된 것이다.

3층 탑신에서는 고려 전기에 조성된 금동보살좌상 한 구가, 1층 탑신에서는 조선 초기에 조성된 금동아미타여래삼존좌상 세 구가 나왔다. 아미타여래를 가운데 두고, 왼쪽에는 관음보살, 오른쪽에는 지장보살이 협시한 모습이었다. 탑 속에 불상을 봉안하는 것은 그 자체로 나라와 왕실의 평안을 기원하는 신앙의 표현이었다. 지금까지 발견된 탑 봉안 아미타여래삼존상 가운데 구성이 가장 온전하고 규모도 크며 보존 상태도 좋아, 고려에서 조선으로 이어지는 불교 조각사와 탑 내 불상 봉안 신앙을 밝히는 귀중한 자료로 평가받는다.

수백 년 동안 탑 속 어둠에 잠겨 있던 불상들은 새벽 불경 소리와 함께 왕실과 백성이 함께 빌었던 그 마음을 고스란히 품은 채, 오늘에 이르러서야 다시 빛을 보았다.', 'Toward the end of winter, at Muryangsa Temple on the slopes of Mount Mansu, lamps were said to be lit before dawn while monks'' chanting of sutras echoed through the valley. As one year drew to a close, members of the royal household were said to visit this temple to pray for the peace of the nation and the wellbeing of the capital. Praying for national peace at Buddhist temples was a tradition that endured across the Goryeo and Joseon royal courts.

The five-story stone pagoda of Muryangsa, built in the early Goryeo period, is known for its solid, weighty form and has long stood at the heart of the temple. Yet another secret held within this pagoda came to light unexpectedly. In August 1971, during the dismantling and repair of the pagoda, Buddha images enshrined inside its body were discovered.

From the third story came a single gilt-bronze seated bodhisattva image dating to the early Goryeo period. From the first story came three gilt-bronze images of an Amitabha triad from the early Joseon period: Amitabha at the center, flanked by Avalokiteshvara on the left and Kshitigarbha on the right. Enshrining Buddha images within a pagoda was itself an expression of faith, a prayer for the peace of the nation and its royal household. Among all Amitabha triads discovered enshrined within pagodas to date, this set is considered the most complete in composition, largest in scale, and best preserved, offering invaluable evidence for the study of Buddhist sculpture and the practice of pagoda enshrinement from the Goryeo through the Joseon period.

Having rested in the pagoda''s darkness for centuries, these images, still holding the prayers once shared by royalty and commoners alike beneath the sound of dawn chanting, finally returned to light only in the present age.', '冬の終わりが近づく頃、万寿山のふもとに立つ無量寺では、夜明け前から灯りがともされ、僧侶たちが経を唱える声が谷間に響いたと伝えられている。一年の終わりを前に、王室の人々が国の平安と王都の安寧を祈るためにこの寺を訪れたという話である。国の安寧を寺院で祈るという営みは、高麗から朝鮮の王室に至るまで長く受け継がれてきた伝統であった。

無量寺の五層石塔は、重厚な造形美を誇る高麗前期の石塔であり、長きにわたり寺の中心にあり続けてきた。しかしこの塔が抱えていたもう一つの秘密は、思いがけない瞬間に世に現れることとなる。1971年8月、塔の解体修理の過程で、塔の中に安置されていた仏像が発見されたのである。

三層の塔身からは高麗前期に造られた金銅菩薩坐像一体が、一層の塔身からは朝鮮初期に造られた金銅阿弥陀如来三尊坐像三体が見つかった。阿弥陀如来を中央に、左には観音菩薩、右には地蔵菩薩が脇侍として控える構成である。塔の中に仏像を安置することは、それ自体が国と王室の平安を祈る信仰の表れであった。これまでに発見された塔内安置の阿弥陀如来三尊像の中でも、構成が最も整い、規模も大きく、保存状態も良好であり、高麗から朝鮮へと続く仏教彫刻史、そして塔内仏像安置信仰を解明するうえで貴重な資料と評価されている。

数百年にわたり塔の闇の中に眠っていたこれらの仏像は、夜明けの読経の声とともに王室と民が共に祈った、その心をそのまま抱いたまま、今になってようやく再び光のもとへと戻ってきたのである。', '每逢冬末,万寿山下的无量寺相传自破晓时分便点亮灯火,僧侣诵经之声在山谷间回荡。据说,每当一年将尽,王室成员便会前来此寺,祈愿国泰民安、王都平安。在寺院祈求国家安宁,是自高丽至朝鲜王室一脉相承的传统。

无量寺五层石塔建于高丽前期,以厚重庄严的造型闻名,长久以来一直是寺院的中心所在。然而这座塔所珍藏的另一个秘密,却在一个意想不到的时刻重见天日。1971年8月,在石塔解体修缮的过程中,人们发现了塔身内供奉的佛像。

三层塔身中发现了一尊高丽前期的金铜菩萨坐像,一层塔身中则发现了三尊朝鲜初期的金铜阿弥陀如来三尊坐像——阿弥陀如来居中,左胁侍观音菩萨,右胁侍地藏菩萨。在塔内供奉佛像,本身便是祈愿国家与王室平安的信仰表现。在迄今发现的塔内供奉阿弥陀如来三尊像中,这一组构成最为完整、规模最大、保存状态也最为良好,是研究高丽至朝鲜佛教雕刻史及塔内佛像供奉信仰的珍贵资料。

这些在塔中沉睡数百年的佛像,始终承载着王室与百姓在破晓诵经声中共同祈愿的心意,直到今天才重新得见天日。'),
(9, 1, 'SPECIAL', 3, 4, '사비천도와 왕도의 시작', NULL, NULL, NULL, '538년 봄, 웅진의 도성을 뒤로하고 성왕은 새로운 왕도를 향해 발걸음을 옮겼다. 부소산 자락, 지금의 관북리 일대에 이르렀을 때, 그는 마침내 새 왕도에 첫 발을 딛었다.

《삼국사기》 백제본기는 이 순간을 이렇게 전한다. "사비로 도읍을 옮기고, 국호를 남부여라 하였다." 공주 웅진에서 예순세 해를 보낸 백제는 이날 사비로 도읍을 옮기며 나라 이름조차 남부여로 새롭게 고쳤다. 부여씨의 뿌리인 북방의 부여를 잇는다는 뜻을 담아, 새 시대를 향한 의지를 국호에 새긴 것이다. 이날부터 백제가 멸망하는 660년까지, 백이십이 년에 걸친 사비 시대가 비로소 막을 올렸다.

관북리 일대에서 발굴된 목간들은 바로 이 천도 초기의 모습을 생생하게 전한다. 새 왕도를 정비하던 시절 만들어진 수로에서 다량으로 출토된 이 목간들은, 국내 단일 유적에서 확인된 것 중 가장 많은 수량이자 사비기 가장 이른 시기의 기록으로 평가받는다. 목간에 새겨진 간지 가운데 ''경신년''은 540년, ''계해년''은 543년에 해당하니, 이는 성왕이 사비에 첫 발을 디딘 지 불과 두세 해 뒤의 흔적이다.

수도를 옮긴다는 것은 단순히 궁궐을 새로 짓는 일이 아니었다. 도로를 내고 수로를 정비하며 하나의 도시를 처음부터 세워 올리는 일이었다. 나무 조각에 새겨진 간지 두 글자가, 그 분주했던 새 왕도의 첫 시절을 오늘까지 말없이 증언하고 있다.', 'In the spring of 538, King Seong left behind the capital of Ungjin and set out toward a new royal seat. When he reached the foot of Mount Busosan, in what is now the Gwanbuk-ri area, he finally set foot in the new capital.

The Samguk Sagi records this moment plainly: "The capital was moved to Sabi, and the name of the kingdom was changed to Namburyeo." After sixty-three years centered at Ungjin in present-day Gongju, Baekje moved its capital to Sabi that year and even renamed the kingdom itself Namburyeo, Southern Buyeo, embedding in its very name a claim to descent from the northern kingdom of Buyeo and a declared will to begin a new era. From that day until Baekje''s fall in 660, the one-hundred-and-twenty-two-year Sabi period had at last begun.

Wooden tablets excavated from the Gwanbuk-ri area vividly capture this early period of the transfer. Recovered in large numbers from a drainage channel built while the new capital was being laid out, these tablets represent both the greatest number found at any single site in Korea and the earliest surviving records from the Sabi period. Among the cyclical year names inscribed on them, "gyeongsin" corresponds to 540 and "gyehae" to 543, meaning these traces date to only two or three years after King Seong first set foot in Sabi.

Moving a capital was never simply a matter of building a new palace. It meant laying roads, constructing drainage systems, and raising an entire city from the ground up. Two characters carved into a strip of wood still bear silent witness, even now, to the bustling early days of that new royal capital.', '538年春、聖王は熊津の都を後にし、新たな王都へと歩を進めた。扶蘇山のふもと、現在の官北里一帯にたどり着いたとき、彼はついにこの新しい王都に第一歩を踏み入れたのである。

『三国史記』はこの瞬間をこう伝えている。「都を泗沘に移し、国号を南扶余とした」。熊津、すなわち現在の公州で六十三年を過ごした百済は、この年泗沘に遷都し、国号までも南扶余へと改めた。北方の扶余の血脈を受け継ぐという意味を込め、新たな時代への意志を国号そのものに刻んだのである。この日から百済が滅びる660年まで、実に百二十二年にわたる泗沘時代がここに幕を開けた。

官北里一帯から発掘された木簡は、この遷都初期の様子を生き生きと伝えている。新たな王都を整備していた時期に築かれた水路から大量に出土したこれらの木簡は、国内の単一遺跡で確認された中で最も多い数量であり、泗沘期最古の記録として評価されている。木簡に刻まれた干支のうち、「庚申年」は540年、「癸亥年」は543年にあたり、これは聖王が泗沘に初めて足を踏み入れてから、わずか二、三年後の痕跡である。

遷都とは、単に宮殿を新しく建てることではなかった。道を通し、水路を整え、一つの都市をゼロから築き上げることであった。木片に刻まれた二文字の干支が、その慌ただしかった新王都の最初の日々を、今なお静かに物語っている。', '538年春,圣王离开熊津故都,踏上前往新王都的路途。当他抵达扶苏山脚下,即今日官北里一带时,终于在这片新的王都踏出了第一步。

《三国史记》如此记载这一时刻:"移都于泗沘,国号曰南扶余。"百济在熊津(今公州)历经六十三年后,于这一年迁都泗沘,甚至将国号也改为"南扶余",借此表明承续北方扶余血脉之意,并将开创新时代的决心铭刻于国号之中。自此日起直至660年百济灭亡,长达一百二十二年的泗沘时代由此拉开序幕。

在官北里一带发掘出土的木简,生动地记录了迁都初期的真实面貌。这些木简大量出土于新都营建时期修筑的水路遗迹之中,是国内单一遗址中出土数量最多、也是泗沘时期年代最早的资料。木简上所刻的干支之中,"庚申年"对应540年,"癸亥年"对应543年,这意味着这些遗物距圣王初抵泗沘之时,仅仅过去两三年而已。

迁都从来不只是重建一座宫殿那么简单,而是要开辟道路、修整水路,从零开始营造一座城池。刻在木片上的两个干支文字,至今仍无声地见证着那座新王都最初那段繁忙的岁月。'),
(10, 3, 'SPECIAL', 3, 4, '사비천도와 왕도의 시작', NULL, NULL, NULL, '538년 봄, 사비로 도읍을 옮긴 지 얼마 지나지 않아, 새 왕도의 한복판에서는 탑을 세우는 공사가 시작되었다고 전해진다. 성왕은 불교를 새로운 왕도의 근간으로 삼고자 했다. 발굴 조사에 따르면 이곳 정림사는 6세기 중엽 처음 창건되어 백제가 멸망하는 그날까지 도성의 중심 사찰로 번창했다.

목탑의 구조를 그대로 돌에 옮긴 듯, 얇고 넓게 뻗은 지붕돌과 경쾌한 체감의 균형을 갖춘 이 오층석탑은 백제 석탑 양식의 시원으로 평가된다. 나무로 짓던 탑을 돌로 다시 세운다는 것은 결코 쉬운 일이 아니었을 것이다. 그럼에도 백제는 그 어려운 길을 택해, 영원히 무너지지 않을 신앙의 중심을 도성 한가운데 세우고자 했다.

탑이 마주하고 있는 강당터에는 지금도 석조여래좌상 한 구가 남아 있다. 극심한 마멸로 세부는 알아보기 어렵지만, 좁아진 어깨와 가슴께로 올린 왼손의 흔적으로 미루어 비로자나불을 형상화한 것으로 짐작된다. 8각의 대좌에는 활짝 핀 연꽃과 눈 모양의 조각이 정성스레 새겨져 있다. 이곳에서 발견된 명문기와를 통해, 이 불상은 백제가 아닌 고려시대에 절을 고쳐 지으며 세운 본존불로 추정된다는 사실이 밝혀졌다.

성왕이 새 왕도의 근간으로 세운 탑과, 그로부터 수백 년 뒤 고려 사람들이 세운 불상이 남북으로 마주 앉아 있다. 하나의 절터 위에 서로 다른 시대가 겹겹이 쌓여, 오늘도 말없이 마주 보고 있다.', 'In the spring of 538, not long after the capital was moved to Sabi, construction of a pagoda is said to have begun at the very heart of the new royal city. King Seong sought to make Buddhism the foundation of this new capital. According to excavation records, the temple standing here, Jeongnimsa, was first founded in the mid-sixth century and flourished as the central temple of the capital until the very day Baekje fell.

Its five-story stone pagoda, with thin, wide-spreading roof stones and a light, balanced proportion that seems to translate the structure of a wooden pagoda directly into stone, is regarded as the origin of Baekje stone pagoda style. Rebuilding in stone what had once been built in wood was no simple undertaking. Yet Baekje chose that difficult path, seeking to raise at the center of its capital a symbol of faith that would never collapse.

Facing the pagoda, at the site once occupied by the temple''s lecture hall, a stone seated Buddha still remains today. Severe erosion has worn away most of its detail, but the narrowed shoulders and the trace of a left hand raised toward the chest suggest it depicts Vairocana Buddha. Its octagonal pedestal, carved with far greater care than the statue itself, bears fully bloomed lotus petals and eye-shaped motifs across three tiers. Inscribed roof tiles found at the site revealed that this Buddha was not made during the Baekje period at all, but was enshrined as the main image when the temple was rebuilt during the Goryeo dynasty.

A pagoda that King Seong raised as the foundation of a new capital, and a Buddha image that people of Goryeo placed centuries later, now sit facing one another across the same temple ground, north to south, different eras layered silently, one upon the other, still facing each other today.', '538年春、泗沘への遷都から間もなく、新たな王都の中心では塔を建てる工事が始まったと伝えられている。聖王は仏教をこの新しい王都の礎にしようとしたのである。発掘調査によれば、ここ定林寺は6世紀半ばに創建され、百済が滅びるその日まで都城の中心寺院として栄えた。

薄く広がる屋根石と軽やかな均整の取れた比率を持つこの五層石塔は、木塔の構造をそのまま石に写し取ったかのようであり、百済石塔様式の始まりと評価されている。かつて木で建てていた塔を石で新たに建て直すことは、決して容易な道ではなかったはずである。それでも百済はその困難な道を選び、都城の中心に決して崩れることのない信仰の中心を築こうとした。

塔と向かい合う講堂跡には、今も石造如来坐像が一体残っている。激しい摩耗のため細部は判別しがたいが、すぼまった肩と胸元に上げられた左手の痕跡から、毘盧遮那仏を表したものと推測されている。八角の台座には、満開の蓮華と目の形をした文様が丁寧に彫り込まれている。ここで発見された銘文瓦により、この仏像は百済時代のものではなく、高麗時代に寺を建て直した際に安置された本尊仏であることが明らかになった。

聖王が新王都の礎として建てた塔と、それから数百年後に高麗の人々が安置した仏像が、今、南北に向かい合って座っている。一つの寺址の上に、異なる時代が幾重にも重なり、今日もなお静かに向き合い続けている。', '538年春,迁都泗沘后不久,据传新王都的正中央便开始了建塔的工程。圣王欲以佛教作为这座新王都的根基。据发掘调查显示,这里的定林寺始建于6世纪中叶,直至百济灭亡之日,始终是都城的中心寺院。

这座五层石塔,以纤薄舒展的屋檐石与轻盈匀称的比例,仿佛将木塔的结构原样搬到石材之上,被视为百济石塔样式的源头。将原本以木材建造的塔重新以石材立起,绝非易事。然而百济仍选择了这条艰难之路,力图在都城中央树立一座永不倾颓的信仰中心。

塔所面对的讲堂旧址上,至今仍留有一尊石造如来坐像。虽因严重磨损而难辨细部,但从收窄的双肩与抬至胸前的左手痕迹推测,应是毗卢遮那佛的造像。八角形台座雕刻远比佛像本身更为精细,盛开的莲花与眼形纹饰层层分明。此处出土的铭文瓦片显示,这尊佛像并非百济时期所造,而是高丽时代重修寺院时所立的本尊佛。

圣王为新王都奠基而立的石塔,与数百年后高丽人所立的佛像,如今南北相对而坐。同一处寺址之上,不同的时代层层叠叠,至今仍静静地彼此相望。'),
(11, 5, 'SPECIAL', 3, 4, '사비천도와 왕도의 시작', NULL, NULL, NULL, '사비로 도읍을 옮긴 백제는 새 왕도를 지킬 울타리를 세워야 했다. 서남쪽은 백마강을 천연 해자로 삼고, 산과 들이 이어지는 북동쪽에는 성벽을 둘러 도성을 보호했다. 이렇게 쌓아 올린 부여 나성은 삼국 가운데 가장 먼저 조성된 외곽 나성으로 꼽힌다.

1997년 동쪽 성벽 조사를 시작으로 지금까지 서른 차례가 넘는 발굴이 이어지며 나성의 실체가 조금씩 드러나고 있다. 특히 2021년부터 진행된 북성벽 조사에서는 부소산성에서 가증천을 지나 북동쪽으로 뻗어 가는 성벽의 흔적과 새로운 성문터가 확인되었다. 이 문은 바깥쪽이 넓고 안쪽으로 좁아지는 개거식 구조로, 앞서 발굴된 동나성 3문지와 형태가 닮아 있었다. 그리고 이 성문이 확인된 자리는 가증천이 금강과 만나는 지점, 곧 《삼국사기》가 전하는 포구 ''북포''로 추정되는 곳이었다. 왕이 신하들과 함께 이곳에서 잔치를 베풀며 놀았다는 기록이 전하니, 나성의 관문이자 흥겨운 유희의 자리가 한곳에서 겹쳐진 셈이다.

성벽 자체에도 세밀한 기술이 담겨 있다. 저습한 땅에는 유기물을 겹겹이 다져 넣거나 돌을 깔아 대지를 마련한 뒤, 바깥쪽은 사다리꼴 단면의 돌로 견고하게 쌓고 안쪽은 흙을 산처럼 다져 올렸다. 흙은 5에서 10센티미터 두께로 비스듬히 켜켜이 다졌으며, 성벽이 뻗어 가는 방향을 따라 315에서 512센티미터 단위로 공정이 구분되어 있었다. 하나의 성벽이 이렇게 유기적으로, 정교하게 완성되어 갔던 것이다.

오늘도 발굴은 계속되고 있다. 산과 들, 강을 따라 6.6킬로미터 넘게 이어지는 이 울타리는, 백제 사람들이 새 왕도를 지키기 위해 쏟은 정성을 흙과 돌 켜켜이 새긴 채 땅속에서 서서히 제 모습을 드러내고 있다.', 'After moving its capital to Sabi, Baekje needed to build a wall to protect its new royal city. To the southwest, the Baekma River served as a natural moat, while along the northeast, where mountains gave way to open fields, a wall was raised to shield the capital. This structure, known as Buyeo Naseong, is regarded as the earliest outer capital wall built among the Three Kingdoms.

Since excavations began on the eastern wall in 1997, more than thirty rounds of investigation have gradually revealed the wall''s true form. Surveys of the northern wall since 2021 in particular uncovered traces of the fortification extending northeast from Busosanseong, across the Gajeungcheon stream, along with a newly identified gate site. This gate followed an open-cut structure, wide on the outside and narrowing toward the interior, similar in form to Gate 3 of the eastern Naseong excavated earlier. The spot where this gate was found lies where the Gajeungcheon meets the Geum River, believed to be the harbor called Bukpo recorded in the Samguk Sagi. Records tell of a king holding a banquet with his officials at this very harbor, meaning that a gateway of the outer wall and a scene of royal festivity once overlapped at the same location.

The wall itself carries meticulous engineering. In low, wet ground, layers of organic material were packed down or flat stones laid to create a stable base, after which the outer face was built with trapezoidal stones for strength, while the inner side was piled with earth like a mound. The soil was compacted at an angle in layers five to ten centimeters thick, and construction units of roughly 315 to 512 centimeters were identified along the wall''s length, showing how the entire structure was built as one coherent, carefully planned system.

Excavation continues even now. Stretching more than 6.6 kilometers across mountains, fields, and riverbank, this wall is gradually revealing, layer by layer of earth and stone, the care that the people of Baekje poured into protecting their new royal capital.', '泗沘へ遷都した百済は、新たな王都を守る囲いを築く必要があった。南西は白馬江を天然の堀とし、山と野が続く北東には城壁を巡らせて都城を守った。こうして築かれた扶余羅城は、三国の中で最も早く造られた外郭羅城とされている。

1997年の東城壁調査を皮切りに、これまで三十回を超える発掘調査が行われ、羅城の実態が少しずつ明らかになってきた。特に2021年から進められた北城壁の調査では、扶蘇山城から加増川を越えて北東へと延びる城壁の痕跡と、新たな城門跡が確認された。この門は外側が広く内側に向かって狭まる開渠式の構造で、以前発掘された東羅城三号門址と形が似ていた。そしてこの城門が確認された地点は、加増川が錦江(白馬江)と合流する場所であり、『三国史記』が伝える港「北浦」に比定される地域であった。王が臣下たちとともにここで宴を催して遊んだという記録が伝わっており、羅城の関門と、かつての賑やかな宴の場が、同じ場所で重なり合っていたことになる。

城壁そのものにも緻密な技術が込められている。低く湿った土地には有機物を幾重にも突き固め、あるいは平らな石を敷いて地盤を整えたうえで、外側は台形断面の石を用いて堅固に積み上げ、内側は土を山のように盛り上げた。土は五から十センチの厚さで斜めに幾層にも突き固められ、城壁の延びる方向に沿って三百十五から五百十二センチほどの単位で工程が区切られていることも確認された。一つの城壁が、これほど有機的かつ精緻に築き上げられていたのである。

発掘は今も続いている。山や野、川に沿って六・六キロメートルを超えて延びるこの囲いは、新たな王都を守るために百済の人々が注いだ丹精を、土と石の層のうちに刻みながら、今なお地中からその姿を少しずつ現し続けている。', '迁都泗沘之后,百济需要为新王都筑起一道屏障。西南以白马江作为天然护城河,而在山地与平原相接的东北方,则筑起城墙保护都城。如此建成的扶余罗城,被认为是三国之中最早建成的外郭罗城。

自1997年对东城墙展开调查以来,至今已进行三十余次发掘,罗城的真实面貌正逐渐显现。尤其自2021年起对北城墙展开的调查中,发现了自扶苏山城穿过加增川向东北延伸的城墙痕迹,以及一处新确认的城门遗址。这座城门为外宽内窄的开渠式结构,与此前发掘的东罗城三号门址形制相似。而这座城门被发现的地点,正是加增川与锦江(白马江)交汇之处,推测即为《三国史记》所载的渡口"北浦"。史书记载国王曾与群臣在此设宴游乐,这意味着罗城的关口与昔日宴饮欢聚之地,竟重叠于同一处。

城墙本身也蕴含着精细的工艺。在低洼潮湿之地,或层层夯入有机物,或铺设平石以稳固地基,之后外侧以梯形断面的石块砌筑以求坚固,内侧则以夯土堆筑如山。夯土以五至十厘米厚度斜向层层夯实,沿城墙走向可辨识出约315至512厘米为一个施工单元,显示出整座城墙是有机地、精心地逐段完成的。

发掘工作至今仍在继续。这道跨越山地、原野与江岸、绵延六点六公里以上的屏障,正一层泥土、一层石块地,缓缓向世人展现百济人为守护新王都所倾注的心血。'),
(12, 6, 'SPECIAL', 3, 4, '사비천도와 왕도의 시작', NULL, NULL, NULL, '538년 봄, 사비로 도읍을 옮긴 지 얼마 되지 않았을 무렵, 지금의 궁남지 자리는 그저 넓게 트인 들판이었을 것이다. 왕궁 남쪽으로 펼쳐진 이 땅에 무엇이 들어설지, 그 무렵에는 아무도 알지 못했다.

《삼국사기》 백제본기는 이곳의 훗날을 이렇게 전한다. "무왕 35년 봄 삼월, 궁궐 남쪽에 못을 파고, 이십여 리 밖에서 물을 끌어들였다. 못 언덕에는 버드나무를 심고, 물 가운데에는 섬을 쌓아 방장선산을 본떴다." 538년의 봄으로부터 아흔여섯 해가 흐른 뒤에야, 이 들판은 비로소 신선이 산다는 전설의 산을 품은 왕실 정원으로 다시 태어났다.

한 세기에 가까운 시간 동안 이 땅에는 무슨 일이 있었을까. 사비 도성이 자리를 잡아 가고, 왕궁과 관청과 사찰이 하나둘 세워지는 동안, 도성 남쪽 이 너른 땅은 조용히 그 차례를 기다리고 있었을 것이다. 새 왕도의 밑그림이 그려지던 초기에는, 이 자리가 언젠가 왕과 빈어가 배를 띄우고 노닐 연못이 되리라고는 누구도 상상하지 못했을 것이다.

들판이었던 자리가 연못이 되기까지 걸린 그 오랜 시간은, 사비 백제가 하루아침에 완성된 도시가 아니라 여러 대에 걸쳐 조금씩 자라난 왕도였음을 말해준다. 지금 이 자리에 남은 물빛은, 한 왕조가 새 수도에 품었던 오래된 가능성이 마침내 피어난 흔적이다.', 'In the spring of 538, not long after the capital had been moved to Sabi, the ground where Gungnamji Pond now lies would have been nothing more than an open field. What might one day rise on this land south of the royal palace, no one at that time could have known.

The Samguk Sagi records what would later happen here: "In the third month of spring, in the thirty-fifth year of King Mu''s reign, a pond was dug south of the palace, and water was drawn in from more than twenty ri away. Willows were planted along its banks, and an island was built at its center, modeled after Mount Fangzhang." Ninety-six years after that spring of 538, this same field was finally reborn as a royal garden holding within it a legendary mountain said to be home to immortals.

What happened on this land during that near-century in between? As the capital of Sabi gradually took shape, and the royal palace, government offices, and temples rose one by one, this broad stretch of land south of the city likely waited quietly for its turn. In the early days, when the blueprint for the new capital was still being drawn, no one could have imagined that this very spot would one day become a pond where the king and his consorts would sail a boat in leisure.

The long span of time it took for a field to become a pond speaks to something larger: Sabi Baekje was never a city completed overnight, but one that grew gradually across generations. The water that now rests here is the trace of a possibility a dynasty once quietly held for its new capital, one that finally came into bloom.', '538年春、泗沘への遷都から間もない頃、今の宮南池がある場所は、ただ広く開けた野原にすぎなかったはずである。宮殿の南に広がるこの土地に、いつか何が築かれるのか、その頃は誰も知る由もなかった。

『三国史記』はこの地の後の姿をこう伝えている。「武王三十五年春三月、宮殿の南に池を穿ち、二十余里の彼方より水を引いた。岸には柳を植え、水中には島を築いて方丈仙山になぞらえた」。538年のあの春から九十六年の歳月を経て、この野原はようやく、仙人が住むと伝えられる伝説の山を抱く王室庭園として生まれ変わったのである。

一世紀近くにわたるこの間、この土地には何があったのだろうか。泗沘の都が徐々に形を整え、王宮や役所、寺院が一つ、また一つと建てられていく中、都城の南に広がるこの広大な土地は、静かにその順番を待っていたのかもしれない。新たな王都の青写真が描かれ始めたばかりの頃、この場所がいつか王と嬪御が舟を浮かべて遊ぶ池になるとは、誰も想像しなかったはずである。

野原が池へと変わるまでにかかったその長い歳月は、泗沘百済が一朝一夕に完成した都市ではなく、幾世代にもわたって少しずつ育っていった王都であったことを物語っている。今この場所に残る水面は、一つの王朝がかつて新たな都に密かに抱いていた可能性が、ついに花開いた跡なのである。', '538年春,迁都泗沘不久,如今宫南池所在的这片土地,当时不过是一片开阔的田野。宫殿以南这片土地日后将会变成什么模样,那时无人知晓。

《三国史记》记载了这里日后的故事:"武王三十五年春三月,穿宫南池,引水二十余里。四岸植以杨柳,水中筑岛屿,拟方丈仙山。"自538年那个春天算起,又过了九十六年,这片田野才终于蜕变为一座怀抱传说仙山的王室园林。

在这近一个世纪的岁月里,这片土地又经历了什么?随着泗沘都城逐渐成形,王宫、官署与寺院相继落成,都城南面的这片辽阔土地,大概只能静静等待属于自己的时刻。在新王都蓝图初绘的那些年月里,恐怕没有人能想到,这里日后会成为国王与嫔御泛舟游乐的池塘。

从田野变为池塘所耗费的这段漫长岁月,恰恰说明泗沘百济并非一夜建成的都城,而是历经数代才逐渐成长起来的王都。如今这里留存的一池碧水,正是一个王朝当年悄然怀抱的可能,终于绽放的痕迹。'),
(13, 13, 'SPECIAL', 3, 4, '사비천도와 왕도의 시작', NULL, NULL, NULL, '사비 도성 서쪽, 백마강이 크게 굽이도는 자리에 나루가 있었다. 사람들은 이곳을 구드래나루라 불렀다. 사비 시대 백제에게 이 나루는 단순한 뱃길의 시작점이 아니라, 중국과 왜를 잇는 국제 교역과 외교의 관문이었다.

《일본서기》는 백제와 왜 사이에 오간 교류를 여러 차례 전한다. 흠명천황 13년의 기록에는 백제 성왕이 노리사치계를 보내 불상과 경론을 전했다는 이야기가 실려 있다. 사신과 승려, 학자와 장인들이 이 백마강 물길을 따라 사비 도성을 오갔고, 그 발걸음이 시작되고 끝나는 자리가 바로 이 나루였을 것으로 여겨진다.

구드래 일원 유적에서는 이러한 나루의 번성을 짐작하게 하는 흔적이 발굴을 통해 드러났다. 건물의 기둥을 받쳤던 초석들이 무리 지어 출토되었는데, 이는 나루 인근에 사신을 맞이하고 물자를 갈무리하던 규모 있는 건물이 있었음을 보여준다. 오가는 이들을 맞고 보내던 관사나 창고가 이 강가에 늘어서 있었을 풍경이 그려진다.

지금도 백마강은 그때와 다름없이 굽이쳐 흐른다. 그 물결 위로 오간 것은 사람과 물자만이 아니었다. 불교와 학문, 기술과 사상이 이 나루를 거쳐 바다 건너로, 또 대륙으로부터 사비 도성으로 흘러들었다. 강물은 말이 없지만, 그 위에 새겨진 교류의 역사는 오늘까지 흐르고 있다.', 'West of the Sabi capital, where the Baekma River curved in a wide bend, stood a ferry landing known as Gudeurae Naru. For Baekje during the Sabi period, this was no ordinary starting point for river travel. It served as a gateway for international trade and diplomacy linking the kingdom to China and to Wa, the ancient state of Japan.

The Nihon Shoki records several exchanges between Baekje and Wa. According to its account for the thirteenth year of Emperor Kinmei, King Seong of Baekje sent an envoy named Nori Sachigye bearing a Buddha image and Buddhist scriptures. Envoys, monks, scholars, and craftsmen traveled the waters of the Baekma River to and from the capital of Sabi, and it is believed that this very landing marked both the beginning and end of many such journeys.

Excavations at the Gudeurae site have uncovered traces suggesting just how active this landing once was. Clusters of stone column bases, once used to support the pillars of buildings, were recovered there, indicating that substantial structures once stood near the ferry, buildings likely used to receive envoys and store goods. One can picture guesthouses and warehouses lining this riverbank, welcoming and sending off travelers.

The Baekma River still bends through the same course today as it did then. What once traveled upon its waters was not only people and goods. Buddhism, scholarship, technology, and ideas flowed through this landing, crossing the sea outward and arriving inward from the continent to the capital of Sabi. The river itself says nothing, but the history of exchange carved into its currents still flows on today.', '泗沘の都の西、白馬江が大きく蛇行する場所に、一つの渡し場があった。人々はこれを求礼渡し（クドゥレ）と呼んだ。泗沘時代の百済にとって、この渡し場は単なる船路の始まりではなく、中国と倭とを結ぶ国際交易と外交の玄関口であった。

『日本書紀』は百済と倭の間で交わされた交流を幾度も伝えている。欽明天皇十三年の条には、百済の聖王が怒唎斯致契を遣わし、仏像と経論を伝えたという記事が記されている。使者や僧侶、学者や工匠たちは、この白馬江の水路をたどって泗沘の都を行き来し、その旅の始まりと終わりの地が、まさにこの渡し場であったと考えられている。

求礼一帯の遺跡発掘調査では、この渡し場のかつての繁栄を物語る痕跡が明らかになった。建物の柱を支えた礎石が群をなして出土し、渡し場の近くに、使者を迎え、物資を管理するための規模の大きな建物があったことを示している。行き来する人々を迎え送った館舎や倉庫が、この川辺に立ち並んでいた光景が思い浮かぶ。

白馬江は今もあの頃と変わらず、同じように蛇行しながら流れている。その流れの上を行き来したのは、人と物資だけではなかった。仏教や学問、技術や思想が、この渡し場を経て海の向こうへ、そして大陸から泗沘の都へと流れ込んでいった。川は何も語らないが、そこに刻まれた交流の歴史は、今日もなお静かに流れ続けている。', '泗沘都城以西,白马江大幅蜿蜒之处,有一座渡口,人们称之为"仇德来渡"。对泗沘时期的百济而言,这里绝非单纯的航运起点,而是连接中国与倭(古代日本)的国际贸易与外交门户。

《日本书纪》多次记载了百济与倭之间的交流。据其钦明天皇十三年条记载,百济圣王曾派遣使者怒唎斯致契,携带佛像与经论前往倭国。使节、僧侣、学者与工匠沿着白马江的水路往来于泗沘都城之间,而这处渡口,正被认为是许多旅程的起点与终点所在。

在仇德来一带遗址的发掘中,出土的遗迹让人得以窥见这处渡口昔日的繁盛。成群出土的柱础石,曾用于支撑建筑立柱,说明渡口附近曾建有规模可观的建筑,应是用于接待使节、储存物资之所。可以想见,当年江边曾排列着迎来送往的馆舍与仓库。

如今,白马江依旧如当年那样蜿蜒流淌。曾在这江面上往来的,不只是人员与货物。佛教、学问、技术与思想,经由这处渡口,向海外流出,又从大陆涌入泗沘都城。江水无言,但那段交流的历史,至今仍在其中静静流淌。'),
(14, 3, 'SPECIAL', 5, 6, '백제 문화 전성기', NULL, NULL, NULL, '[ 대주제 ] : 백제 문화 전성기
[ 소주제 ] : 승려도림(道琳)은 삼국시대 고구려의 승려로, 장수왕이 백제 정세를 알아보기 위해 첩자로 파견한 인물로 전해집니다
[ 연계인물 ] : 승려 도림

정림사지 오층석탑은 백제 사비시대 문화의 정수를 보여주는 석탑입니다. 그러나 이 탑이 서 있는 사비 시대의 배경에는, 백제 왕실을 뒤흔든 첩자 한 명의 이야기가 숨어 있습니다.

5세기 중반, 고구려 장수왕은 백제를 도모하기 위해 첩자를 찾았고, 승려 도림(道琳)이 자원했습니다. <삼국사기> 개로왕 21년조는 이렇게 기록합니다. "신이 어려서부터 바둑을 배워 자못 신묘한 경지에 들었으니, 바라건대 대왕의 곁에서 알려 드리고자 합니다." 도림은 뛰어난 바둑 솜씨로 개로왕의 신임을 얻은 뒤, 대규모 토목 공사를 벌이도록 부추겼습니다. 성곽과 궁실을 웅장하게 짓게 하니 나라의 창고는 비어가고 백성은 곤궁해졌습니다.

임무를 마친 도림이 돌아가 소식을 전하자, 장수왕은 475년 백제의 도읍 한성을 함락시켰습니다. <삼국사기>는 개로왕의 최후를 이렇게 전합니다. "고구려 장수 재증걸루 등이 왕을 보고 말에서 내려 절을 하고, 왕의 낯을 향하여 세 번 침을 뱉고 죄목을 따진 다음 포박하여 아차성 밑으로 보내어 죽이게 하였다."

이 위기 속에서 백제는 도읍을 웅진으로, 다시 사비로 옮기며 재기를 도모했습니다. 그리고 사비 시대에 이르러 백제 문화는 오히려 전성기를 맞이했으니, 그 결실 가운데 하나가 바로 이 정림사지 오층석탑입니다. 탑신의 기둥은 가운데가 볼록하고 위아래가 좁은 배흘림 기법으로 다듬어져, 목조 건축의 유연함을 돌에 옮긴 듯한 세련된 균형미를 지니고 있습니다.

하지만 이 탑에는 또 다른 역사도 함께 새겨져 있습니다. 백제가 멸망한 660년, 당나라 장수 소정방은 탑신에 자신의 공적을 새겨 넣었고, 이로 인해 한때 이 탑은 ''평제탑''이라 잘못 불리기도 했습니다. 첩자의 계략으로 흔들렸던 나라가 문화의 정점을 이루고, 정복자의 기록을 몸에 새긴 채 천오백 년을 견뎌온 탑은, 오늘도 부여의 들판을 지키고 있습니다.', '[ Main Theme ] : The Golden Age of Baekje Culture
[ Sub-theme ] : The monk Dorim (道琳) was a Goguryeo monk of the Three Kingdoms period, said to have been sent by King Jangsu as a spy to assess conditions in Baekje.
[ Related Figure ] : The monk Dorim

The Five-Story Stone Pagoda at the Jeongnimsa Temple site stands as one of the finest achievements of Baekje culture during its golden age in the Sabi period. Yet behind this era of prosperity lies the story of a spy who once shook the Baekje royal court.

In the mid-5th century, King Jangsu of Goguryeo sought someone to infiltrate Baekje, and a monk named Dorim volunteered. The <Samguk Sagi>, King Gaero''s 21st year entry, records his words this way: "Since my youth I have studied the game of baduk and reached a rather subtle mastery of it. I wish to serve at the side of the great king and share what I know." Through his skill at the board, Dorim won the trust of King Gaero, then persuaded him to launch massive construction projects. The royal treasury emptied and the people fell into hardship.

Once his mission was complete, Dorim returned and reported what he had seen. In 475, King Jangsu captured the Baekje capital of Hanseong. The <Samguk Sagi> records King Gaero''s final moments this way: "The Goguryeo general Jaejeung Geolru and his men, upon seeing the king, dismounted, bowed, spat three times toward his face, denounced his crimes, bound him, and sent him beneath Achasan Fortress to be killed."

Out of this crisis, Baekje moved its capital first to Ungjin, then to Sabi, seeking to rebuild. It was in this Sabi period that Baekje culture reached new heights, and one of its finest fruits is this very pagoda. Its stone pillars are carved with a subtle entasis, bulging slightly at the center and narrowing toward the top and bottom, translating the grace of wooden architecture into stone.

Yet the pagoda carries another layer of history as well. After Baekje fell in 660, the Tang general Su Dingfang had his own achievements inscribed on its body, which once led people to mistakenly call it the "Pyeongje Pagoda." A kingdom once shaken by a spy''s scheme rose to the height of its culture, and this pagoda, bearing its conqueror''s record upon its own stone, still stands today over the fields of Buyeo.', '[ 大主題 ] : 百済文化の全盛期
[ 小主題 ] : 道琳(どうりん)は三国時代高句麗の僧侶で、長寿王が百済の情勢を探るために間者として派遣した人物と伝えられています。
[ 関連人物 ] : 僧侶・道琳

定林寺址五重石塔は、百済泗沘時代の文化的絶頂を今に伝える石塔です。しかし、この繁栄の時代の陰には、百済王室を揺るがした一人のスパイの物語が隠されています。

五世紀半ば、高句麗の長寿王は百済に送り込む間者を探しており、これに僧侶の道琳が名乗り出ました。<三国史記>蓋鹵王二十一年条は彼の言葉をこう記しています。「私は幼い頃より囲碁を学び、いささか妙なる境地に達しました。どうか大王のおそばでお仕えしたく存じます。」道琳は優れた囲碁の腕前で蓋鹵王の信頼を得ると、大規模な土木工事を持ちかけました。国庫は底をつき、民は困窮しました。

任務を終えた道琳が戻って報告すると、長寿王は475年に百済の都・漢城を陥落させました。<三国史記>は蓋鹵王最期の様子をこう伝えています。「高句麗の将、再曾桀婁らは王を見ると馬を下りて拝礼し、王の顔に三度唾を吐きかけてその罪を責め、縛り上げて阿且城の麓へ送り、殺させた。」

この危機の中、百済は都を熊津へ、さらに泗沘へと移し、再興を図りました。そして泗沘時代に至り、百済の文化はむしろ最盛期を迎え、その結晶の一つがこの定林寺址五重石塔なのです。塔身の柱は中央がわずかに膨らみ、上下が細くなるエンタシスの技法で仕上げられ、木造建築のしなやかさを石に映しています。

しかし、この塔にはもう一つの歴史も刻まれています。百済が滅亡した660年、唐の将軍・蘇定方は自らの功績をこの塔身に刻み、そのため一時「平済塔」と誤って呼ばれることもありました。スパイの策略に揺らいだ国が文化の頂点を築き、征服者の記録をその身に刻んだこの塔は、今日も扶余の野に立っています。', '[ 主题 ] : 百济文化鼎盛期
[ 子主题 ] : 道琳是三国时代高句丽的僧人,相传为长寿王派往百济刺探国情的间谍。
[ 关联人物 ] : 僧人道琳

定林寺址五层石塔,是百济泗沘时代文化鼎盛的代表之作。然而,在这一繁荣时代的背后,却隐藏着一位间谍动摇百济王室的往事。

公元五世纪中叶,高句丽长寿王为图谋百济,寻找间谍,僧人道琳应召前往。《三国史记》盖卤王二十一年条如此记载他的话:"臣自幼学弈,颇入妙境,愿在大王身边效力。"道琳凭借高超的棋艺赢得盖卤王的信任,随后劝说其大兴土木,致使国库空虚,百姓困苦。

任务完成后,道琳返回禀报,长寿王于475年攻陷百济都城汉城。《三国史记》如此记载盖卤王的最后时刻:"高句丽将领再曾桀娄等见王,下马而拜,向王面唾之三次,数其罪状,缚而送于阿且城下杀之。"

在这场危机之中,百济先后迁都熊津,再迁泗沘,力图复兴。正是在泗沘时代,百济文化反而迎来了鼎盛时期,而这座定林寺址五层石塔正是其中的结晶之一。塔身的石柱采用了中间微微鼓起、上下收窄的卷杀技法,将木构建筑的柔和之美移植于石上。

然而,这座石塔上还镌刻着另一段历史。公元660年百济灭亡后,唐将苏定方在塔身刻下了自己的战功,这座塔也因此一度被误称为"平济塔"。一个曾因间谍之计而动摇的国度,缔造出文化的巅峰,这座刻有征服者印记的石塔,至今仍矗立在扶余的原野之上。'),
(15, 4, 'SPECIAL', 5, 6, '백제 문화 전성기', NULL, NULL, NULL, '[ 대주제 ] : 백제 문화 전성기
[ 소주제 ] : 위덕왕 시대, 능산리 절터에서 금동대향로가 제작되다. 전성기 백제 공예의 정점. 이 향로가 이 땅에 묻히다
[ 연계유물 ] : 금동대향로

554년, 백제는 큰 위기를 맞았습니다. <삼국사기>는 이렇게 기록합니다. "왕은 신라를 습격하고자 하여 친히 보병과 기병 50명을 거느리고 밤에 구천에 이르렀다. 신라의 복병이 일어나자 더불어 싸웠으나 난병에게 해침을 당하여 죽었다." 관산성 전투에서 성왕이 목숨을 잃은 것입니다. 태자 창이 뒤를 이어 왕위에 올랐으니, 그가 바로 위덕왕입니다.

위덕왕은 아버지의 명복을 빌기 위해 왕릉이 모인 능산리 언덕 아래에 절을 세웠습니다. <창왕명 석조사리감>의 명문은 이렇게 전합니다. "백제 창왕 13년, 태세 정해에 매형공주가 사리를 공양하였다." 567년, 위덕왕의 누이가 사리를 봉안하며 절의 창건을 도운 사실이 돌에 새겨져 오늘까지 남아 있습니다.

이 절에서 백제 공예의 정점이라 불리는 향로 하나가 만들어졌습니다. 받침에는 연꽃을 입에 문 용이 하늘로 고개를 쳐들고, 몸체에는 스물세 개의 산봉우리가 겹겹이 솟아 신선의 세계를 이루며, 그 사이로 피리와 북을 연주하는 다섯 악사와 사냥하는 사람들, 상상 속의 짐승들이 새겨졌습니다. 뚜껑 꼭대기에는 여의주를 문 봉황이 날개를 편 채 서 있습니다. 이것이 훗날 금동대향로라 불리게 될 유물입니다.

그러나 이 향로는 오래 쓰이지 못했습니다. 백제가 무너지던 660년 무렵, 절의 공방에서 향로는 급히 물이 고인 나무 수조 속에 묻혔습니다. 서두른 손길이었는지, 위기를 피하려는 손길이었는지는 알 수 없습니다. 그렇게 향로는 천삼백여 년을 땅속에서 침묵했습니다.

1993년, 능산리사지 발굴조사에서 흙에 덮인 향로가 다시 세상에 나왔습니다. 성왕을 추모하기 위해 세운 절에서, 백제 문화가 가장 빛나던 순간의 솜씨가 고스란히 드러난 것입니다. 금동대향로는 이제 한 시대의 정점과, 그 정점이 묻혀야 했던 순간을 함께 증언하고 있습니다.', '[ Main Theme ] : The Golden Age of Baekje Culture
[ Sub-theme ] : In the era of King Wideok, the Gilt-bronze Incense Burner was crafted at the Neungsan-ri temple site — the pinnacle of Baekje craftsmanship at its height. This incense burner was later buried in this land.
[ Related Artifact ] : The Gilt-bronze Incense Burner of Baekje

In 554, Baekje faced a devastating crisis. The <Samguk Sagi> records: "The king wished to raid Silla, and personally led fifty infantry and cavalry troops, reaching Guchon by night. Silla''s ambush troops rose up and fought against him, and he was killed by the chaos of battle." King Seong lost his life at the Battle of Gwansanseong. His crown prince, Chang, succeeded him to the throne — this was King Wideok.

To pray for his father''s soul, King Wideok built a temple at the foot of the Neungsan-ri hills, where the royal tombs are gathered. The inscription on the <Stone Reliquary of King Chang> records: "In the thirteenth year of King Chang of Baekje, in the year jeonghae, Princess Maehyeong offered the śarīra." In 567, the king''s sister enshrined the relics and helped found the temple — a fact carved in stone that survives to this day.

At this temple, an incense burner regarded as the pinnacle of Baekje craftsmanship was made. Its base is a dragon, head raised toward the sky, holding a lotus in its mouth. Its body rises into twenty-three overlapping mountain peaks forming a realm of immortals, among which five musicians play flutes and drums, hunters chase their prey, and imagined creatures move through the scene. At the very top, a phoenix holding a sacred pearl stands with its wings spread. This is the object that would later be known as the Gilt-bronze Incense Burner of Baekje.

Yet the incense burner was not used for long. Around 660, as Baekje was falling, it was hastily buried in a wooden water trough within the temple''s workshop. Whether the hands that buried it moved in haste or in an attempt to protect it from danger, no one can say for certain. And so the incense burner lay silent underground for some thirteen hundred years.

In 1993, excavations at the Neungsan-ri temple site brought the soil-covered incense burner back into the light. At the very temple built to honor King Seong''s memory, the full skill of Baekje culture at its brightest moment was revealed once more. The Gilt-bronze Incense Burner now stands as a witness both to the height of an era, and to the moment that height had to be buried.', '[ 大主題 ] : 百済文化の全盛期
[ 小主題 ] : 威徳王の時代、陵山里の寺跡で金銅大香炉が作られました。全盛期百済工芸の頂点。この香炉がこの地に埋められました。
[ 関連遺物 ] : 百済金銅大香炉

554年、百済は大きな危機を迎えました。<三国史記>は記します。「王は新羅を襲おうとして、自ら歩兵と騎兵五十を率い、夜に狗川に至った。新羅の伏兵が起こり、これと戦ったが、乱兵に害されて薨じた。」管山城の戦いで聖王が命を落としたのです。太子・昌が跡を継いで王位に就き、これが威徳王です。

威徳王は父の冥福を祈るため、王陵が集まる陵山里の丘のふもとに寺を建てました。<昌王銘石造舎利龕>の銘文はこう伝えています。「百済昌王十三年、太歳丁亥に在り、妹兄公主が舎利を供養す。」567年、威徳王の妹が舎利を奉安し、寺の創建を助けたという事実が、石に刻まれて今日まで残っています。

この寺で、百済工芸の頂点と呼ばれる香炉がひとつ作られました。台座では、蓮の花をくわえた龍が天を仰ぐように首をもたげ、胴部には二十三の山々が幾重にも連なり神仙の世界を成し、その間には笛や太鼓を奏でる五人の楽師、狩りをする人々、想像上の霊獣たちが刻まれています。蓋の頂には、如意宝珠をくわえた鳳凰が翼を広げて立っています。これがのちに百済金銅大香炉と呼ばれることになる遺物です。

しかし、この香炉が使われた期間は長くありませんでした。百済が滅びゆく660年ごろ、寺の工房で香炉は水を溜めた木製の水槽の中に急いで埋められました。慌てて埋めた手だったのか、危機から守ろうとした手だったのかは、今となっては分かりません。こうして香炉はおよそ千三百年もの間、地中で沈黙していました。

1993年、陵山里寺址の発掘調査によって、土に覆われた香炉が再び世に現れました。聖王を追悼するために建てられたこの寺で、百済文化が最も輝いた瞬間の技が、そのまま姿を現したのです。百済金銅大香炉は今、一つの時代の頂点と、その頂点が埋められねばならなかった瞬間を、共に物語っています。', '[ 主题 ] : 百济文化鼎盛期
[ 子主题 ] : 威德王时代,金铜大香炉在陵山里寺址制成——百济工艺鼎盛时期的巅峰之作。这尊香炉后来被埋藏于这片土地之中。
[ 关联文物 ] : 百济金铜大香炉

公元554年,百济遭遇了巨大的危机。《三国史记》记载:"王欲袭新罗,亲率步骑五十,夜至狗川。新罗伏兵发,与战,为乱兵所害薨。"圣王在管山城之战中丧生。太子昌随后继承王位,他便是威德王。

为祈求父亲冥福,威德王在王陵聚集的陵山里山麓修建了一座寺庙。《昌王铭石造舍利龛》铭文记载:"百济昌王十三年,太岁在丁亥,妹兄公主供养舍利。"公元567年,威德王的妹妹供奉舍利、协助建寺的事实,被刻于石上,留存至今。

正是在这座寺庙中,诞生了一件被誉为百济工艺巅峰之作的香炉。炉座是一条口衔莲花、昂首向天的巨龙;炉身耸立着二十三座层叠的山峰,营造出仙境般的意境,其间雕刻着吹笛击鼓的五位乐师、狩猎的人物以及各种想象中的神兽。炉盖顶端,一只口衔宝珠的凤凰展翅而立。这件器物,便是后来被称为百济金铜大香炉的国宝。

然而,这件香炉并未使用太久。公元660年前后,百济覆灭之际,它被匆忙埋入寺内作坊中一个盛水的木槽里。究竟是仓促之举,还是为躲避战乱而刻意藏匿,如今已无从知晓。就这样,香炉在地下静默了约一千三百年。

1993年,陵山里寺址的发掘调查,让这尊沾满泥土的香炉重见天日。在这座为追念圣王而建的寺庙中,百济文化最灿烂时刻的工艺,完整地展现在世人面前。百济金铜大香炉如今见证着一个时代的巅峰,也见证着那巅峰不得不被埋藏的瞬间。'),
(16, 6, 'SPECIAL', 5, 6, '백제 문화 전성기', NULL, NULL, NULL, '[대주제] 백제 문화 전성기
[장소] 궁남지
[소주제] 634년 초여름, 무왕이 궁남지를 완공하다. 20리 밖에서 물을 끌어오고 섬을 만들고 버드나무를 심다. 연꽃이 피어나는 연못 위에서 뱃놀이를 즐기다
[연계 인물] 선화공주
[유형] 스페셜

634년 초여름.
무왕 즉위 35년째 되던 해.

궁남지가 완성되었습니다.
《삼국사기》는 이 순간을 짧지만 분명하게 기록합니다.
"궁 남쪽에 못을 파고, 물을 이십여 리 밖에서 끌어들였다. 네 언덕에는 버드나무를 심고, 못 가운데에는 섬을 쌓아 방장선산을 본떴다."

이십 리 밖에서 물을 끌어오는 일.
그것은 결코 작은 공사가 아니었습니다.
대규모 토목 기술과 많은 인력이 동원되어야 가능한 일이었습니다.
신선이 산다는 방장산을 못 가운데 섬으로 재현한 것은,
무왕이 꿈꾸던 이상향을 현실의 정원 안에 옮겨 놓으려 한 뜻으로 읽힙니다.

연못이 완성된 뒤, 무왕은 자주 이 물 위에 배를 띄우고 잔치를 열었습니다.
연꽃이 피어나는 여름이면, 왕과 신하들은 배 위에서 술잔을 나누며 풍류를 즐겼습니다.

이 못을 둘러싼 이야기에는 선화공주와의 인연도 함께 전해집니다.
《삼국유사》는 전합니다.
무왕은 어린 시절 서동이라 불리며 신라로 건너가,
선화공주와의 혼인을 암시하는 노래, 서동요를 아이들 사이에 퍼뜨렸습니다.

훗날 왕위에 오른 서동, 곧 무왕.
그가 백제 땅에 이토록 크고 아름다운 못을 완성한 것은,
먼 여정 끝에 얻은 인연과 왕권을 함께 세상에 알리려 한 마음이었을지도 모릅니다.

오늘도 여름이 오면, 궁남지에는 여전히 연꽃이 피어납니다.
천삼백여 년 전 그 여름, 물 위를 오가던 웃음소리는 사라졌지만,
버드나무 그늘과 연못에 비친 하늘은 그날의 정취를 지금도 조용히 간직하고 있습니다.', '[Theme] The Golden Age of Baekje Culture
[Location] Gungnamji Pond
[Subtopic] In the early summer of 634, King Mu completes Gungnamji Pond — drawing water from twenty li away, building an island, planting willows, and boating over blooming lotus flowers
[Related Figure] Princess Seonhwa
[Type] Special

Early summer, 634.
The thirty-fifth year since King Mu took the throne.

Gungnamji Pond was completed.
The Samguk Sagi records the moment briefly but clearly:
"A pond was dug south of the palace, and water was drawn from more than twenty li away. Willows were planted along the four banks, and an island was built at its center, modeled after Mount Fangzhang."

Drawing water from twenty li away.
This was no small undertaking.
It required considerable engineering skill and a large workforce.
Recreating Mount Fangzhang, home of the immortals, as an island within the pond
reads as King Mu''s wish to bring his ideal world into a garden he could see with his own eyes.

Once the pond was completed, King Mu often floated boats upon it and held banquets there.
In summer, when lotus flowers bloomed, the king and his court shared wine and poetry upon the water.

The stories surrounding this pond are also tied to Princess Seonhwa of Silla.
The Samguk Yusa records:
King Mu, known in his youth as Seodong, traveled to Silla
and spread among the children a song hinting at his bond with Princess Seonhwa — the Seodong-yo.

That the young Seodong, once he became king,
went on to complete such a grand and beautiful pond on Baekje soil
may reflect a wish to declare, together, the bond he had won on a distant journey and the authority of his throne.

Even now, lotus flowers bloom at Gungnamji each summer.
The laughter that once drifted across the water some thirteen hundred years ago has long since faded,
yet the shade beneath the willows and the sky reflected on the pond still quietly hold the atmosphere of that season.', '[大テーマ] 百済文化の全盛期
[場所] 宮南池
[小テーマ] 634年初夏、武王が宮南池を完成させる。二十里先から水を引き、島を築き、柳を植え、蓮の花咲く池で舟遊びを楽しむ
[関連人物] 善花公主
[タイプ] スペシャル

634年、初夏。
武王即位から三十五年目。

宮南池が完成しました。
『三国史記』はこの瞬間を簡潔かつ明確に記しています。
「宮の南に池を掘り、水を二十里余り離れた場所から引き入れた。四方の岸には柳を植え、池の中央には島を築いて方丈仙山を模した。」

二十里も離れた場所から水を引く。
それは決して小規模な工事ではありませんでした。
大規模な土木技術と多くの人手が必要だったはずです。
仙人が住むとされる方丈山を池の中の島として再現したことは、
武王が思い描いた理想郷を、現実の庭園に映し出そうとした思いの表れと読み取れます。

池が完成した後、武王はたびたびこの水面に舟を浮かべ、宴を催しました。
蓮の花が咲く夏になると、王と臣下たちは舟の上で杯を交わし、風流なひとときを過ごしました。

この池をめぐる物語には、善花公主との縁も伝えられています。
『三国遺事』は伝えます。
武王は幼い頃、薯童と呼ばれ新羅に渡り、
善花公主との結びつきをほのめかす歌、薯童謡を子どもたちの間に広めました。

かつての薯童、すなわち武王。
彼が百済の地にこれほど壮大で美しい池を完成させたことは、
遠い旅の末に得た縁と王としての権威を、共に世に示そうとした思いだったのかもしれません。

今も夏が来ると、宮南池には蓮の花が咲きます。
千三百年余り前のあの夏、水面に響いていた笑い声は消え去りましたが、
柳の木陰と池に映る空は、今なお静かにあの季節の趣を伝えています。', '[主题] 百济文化的全盛时期
[地点] 宫南池
[小主题] 634年初夏,武王建成宫南池——从二十里外引水、筑岛、植柳,在荷花盛开的池面上泛舟游乐
[相关人物] 善花公主
[类型] 特辑

634年初夏。
武王即位第三十五年。

宫南池落成。
《三国史记》对这一刻作了简短而明确的记载:
"于宫南开凿池塘,从二十余里外引水注入。四岸遍植杨柳,池中筑岛,仿照方丈仙山而建。"

从二十里外引水而来。
这绝非小规模的工程。
需要相当规模的土木技术与大量人力方能完成。
将神仙所居的方丈山以池中岛屿的形式再现,
或许正体现了武王希望把心中理想境界移入现实庭院的心愿。

池塘建成之后,武王常在水面泛舟设宴。
每逢夏日荷花盛开,君臣便在舟中饮酒赋诗,尽享风雅。

围绕这座池塘,还流传着武王与新罗善花公主的一段情缘。
《三国遗事》记载:
武王年少时名为薯童,曾前往新罗,
在孩童间传唱暗示自己与善花公主姻缘的歌谣,即《薯童谣》。

这位少年薯童,后来登上王位,成为武王。
他在百济故土建成如此壮丽的池塘,
或许正是想借此向世人昭示,自己历经远途而获得的姻缘,与作为一国之君的权威。

如今,每逢夏季,宫南池依旧荷花盛开。
一千三百多年前那个夏天,水面上曾经的欢声笑语早已远去,
但杨柳的树荫与倒映在池水中的天空,至今依然静静地保留着那段岁月的情致。'),
(17, 12, 'SPECIAL', 5, 6, '백제 문화 전성기', NULL, NULL, NULL, '[ 대주제 ] : 백제 문화 전성기
[ 소주제 ] : 636년 여름, 무왕이 신하들과 고란사 부근 백마강 북포에서 연회를 열다. 소곡주를 마시고 거문고를 켜며 노래하다. 백제가 가장 빛나던 여름
[ 연계유물 ] : 고란초

636년 여름, 백제는 그 어느 때보다 화려한 한때를 맞이했습니다. <삼국사기> 백제본기 무왕 37년조는 이렇게 기록합니다. "왕이 좌우 신료들과 함께 사비하 북포에서 놀며 잔치를 벌였다. 양쪽 언덕에는 기이한 바위와 괴석이 늘어서 있고 그 사이사이 진귀한 꽃과 풀이 있어 마치 그림과 같았다. 왕은 술을 마시며 한껏 즐거워하여 스스로 거문고를 타며 노래를 부르니 시종하는 자들이 여러 번 춤을 추었다." 이날 이후 사람들은 그 포구를 대왕포라 불렀습니다.

무왕이 신하들과 술잔을 나눈 그 자리는 오늘날 고란사가 서 있는 백마강 기슭에서 멀지 않습니다. 부드럽게 흐르는 강물과 기암절벽이 어우러진 이 물굽이에서, 왕은 소곡주 잔을 기울이며 거문고 가락에 맞춰 노래했다고 전합니다. 나라의 창고가 넉넉하고 백성이 평안했기에 가능했던 풍류였습니다.

고란사 뒤편 바위틈에는 지금도 고란초가 자랍니다. 백제 왕실에 올리는 약수에 이 풀잎을 띄워 진상의 표식으로 삼았다는 이야기가 이 절 이름과 함께 전해 내려옵니다. 무왕이 노래하던 강물도, 바위틈의 여린 고란초도 같은 시절을 함께 지나왔습니다.

그러나 이 풍류의 여름으로부터 스물네 해 뒤, 같은 백마강은 백제 마지막 순간의 물길이 됩니다. 무왕의 아들 의자왕 대에 나라는 무너졌고, 흥겨운 노래가 울리던 대왕포에서 멀지 않은 낙화암 아래로 강물은 여전히 흐릅니다. 가장 눈부셨던 여름의 노래는, 그렇게 강물 위에 오래도록 남았습니다.', '[ Main Theme ] : The Golden Age of Baekje Culture
[ Sub-theme ] : In the summer of 636, King Mu held a banquet with his officials at the northern shore of the Baekma River near Goransa Temple. They drank sogokju wine and sang to the sound of the geomungo — the summer when Baekje shone brightest.
[ Related Artifact ] : Goran Fern

In the summer of 636, Baekje experienced one of its most splendid moments. The <Samguk Sagi>, Baekje Annals, King Mu''s 37th year entry, records: "The king held a feast with his officials at the northern shore of the Sabi River. Strange rocks and unusual stones stood along both banks, interspersed with rare flowers and grasses, as if it were a painting. The king drank wine to his heart''s content, played the geomungo himself and sang, while his attendants danced again and again." From that day, people called the harbor Daewangpo, "the Great King''s Shore."

The place where King Mu shared cups of wine with his officials lies not far from where Goransa Temple now stands along the Baekma River. In this bend of the river, where gentle currents meet dramatic cliffs, the king is said to have tipped cups of sogokju wine and sung to the melody of the geomungo. Such leisure was possible only because the state''s granaries were full and its people at peace.

Even today, Goran fern still grows in the crevices of the rock behind Goransa Temple. A story passed down together with the temple''s name tells that its leaves were floated on the spring water offered to the royal court, marking the water as fit for the king. The river where King Mu once sang and the delicate fern in the rock crevice passed through that same era together.

Yet twenty-four years after that summer of leisure, the same Baekma River became the final waterway of Baekje''s last days. Under King Uija, King Mu''s son, the kingdom fell, and not far from Daewangpo, where joyful songs once rang out, the river still flows beneath Nakhwaam Rock. The song of that brightest summer has lingered upon the water ever since.', '[ 大主題 ] : 百済文化の全盛期
[ 小主題 ] : 636年の夏、武王が臣下たちと皐蘭寺付近の白馬江北浦で宴を開きました。小谷酒を飲み、琴を奏でて歌いました。百済が最も輝いた夏です
[ 関連遺物 ] : 皐蘭草

636年の夏、百済はかつてないほど華やかな時を迎えました。<三国史記>百済本紀・武王三十七年条はこう記しています。「王は左右の臣僚とともに泗沘河の北浦で宴遊した。両岸には奇岩怪石が立ち並び、その間に珍しい花や草があり、まるで一幅の絵のようであった。王は酒を飲んで大いに楽しみ、自ら琴を弾いて歌い、従う者たちは幾度も舞った。」この日以来、人々はその渡し場を大王浦と呼びました。

武王が臣下たちと杯を交わしたその場所は、今日皐蘭寺が立つ白馬江のほとりからそう遠くありません。緩やかな川の流れと奇岩が織りなすこの水辺で、王は小谷酒の杯を傾け、琴の調べに合わせて歌ったと伝えられています。国庫が満ち、民が安らかであったからこそ叶った風流でした。

皐蘭寺の裏手の岩の隙間には、今も皐蘭草が生えています。王室に献上する泉の水にこの草の葉を浮かべ、献上の証としたという話が、寺の名とともに語り継がれています。武王が歌ったあの川も、岩の隙間の可憐な皐蘭草も、同じ時代をともに生き抜いてきました。

しかし、この風流の夏から二十四年の後、同じ白馬江は百済最後の日々の水路となりました。武王の子・義慈王の代に国は滅び、かつて楽しい歌声が響いた大王浦から遠くない落花岩の下を、川は今も流れています。あの最も輝いた夏の歌は、そうして川の上に長く残り続けました。', '[ 主题 ] : 百济文化鼎盛期
[ 子主题 ] : 公元636年夏,武王与臣僚在皋兰寺附近的白马江北浦设宴。饮小谷酒,抚玄琴而歌。那是百济最灿烂的一个夏天
[ 关联文物 ] : 皋兰草

公元636年夏,百济迎来了前所未有的辉煌时刻。《三国史记》百济本纪武王三十七年条记载:"王与左右臣僚游宴于泗沘河北浦。两岸奇岩怪石错立,间以奇花异草,如画图。王饮酒极欢,鼓琴自歌,从者屡舞。"自那日起,人们便将那处渡口称为大王浦。

武王与臣僚举杯畅饮之地,距今日皋兰寺所在的白马江畔不远。在这段江水缓流、奇岩相映的河湾中,武王据说曾举起小谷酒杯,伴着玄琴的旋律放声歌唱。国库充盈、百姓安乐,方才成就了这般风流。

皋兰寺后的岩缝间,至今仍生长着皋兰草。相传王室所饮的泉水中会漂浮这种草叶,以此作为进献之水的印记,这一说法与寺名一同流传至今。武王曾歌唱过的江水,与岩缝中纤细的皋兰草,一同经历了那个时代。

然而,在这风流的夏天过去二十四年后,同一条白马江成了百济最后岁月的水路。到了武王之子义慈王时,王国覆灭,在昔日欢歌回荡的大王浦不远处,落花岩下的江水依旧流淌。那个最灿烂夏天的歌声,就这样长久地留在了江面之上。'),
(18, 13, 'SPECIAL', 5, 6, '백제 문화 전성기', NULL, NULL, NULL, '[ 대주제 ] : 백제 문화 전성기
[ 소주제 ] : 무왕 전성기, 구드래에 왜와 중국의 배가 가장 많이 드나들다. 오경박사·의박사·역박사가 이 나루에서 왜로 건너가 일본 고대 문화의 씨앗을 심다
[ 연계유물 ] : 칠지도 모형

무왕이 다스리던 시절, 백제는 사비의 관문이었던 구드래나루에 그 어느 때보다 많은 배가 드나들었습니다. 중국과 왜를 오가는 사신선과 상선이 백마강을 타고 이 나루에 닿았고, 백제의 학문과 기술은 이 물길을 따라 바다 건너로 전해졌습니다.

<일본서기>는 스이코 천황 10년, 즉 백제 무왕 3년인 602년의 일을 이렇게 기록합니다. "백제의 승려 관륵이 와서 역서와 천문·지리서, 그리고 둔갑방술서를 바쳤다." 관륵은 왜국의 젊은 학생들에게 역법과 천문, 방술을 나누어 가르쳤고, 이들은 각기 그 분야에서 일가를 이루었다고 전합니다. 이보다 앞서 성왕과 위덕왕 대에도 오경박사와 의박사, 역박사가 교대로 바다를 건너, 유학과 의술과 셈법을 왜 땅에 심어 두었습니다.

이 오래된 교류의 뿌리는 무왕의 시대보다 훨씬 전으로 거슬러 올라갑니다. 백제가 왜왕에게 보낸 칠지도에는 이런 글귀가 새겨져 있습니다. "지금까지 이런 칼이 없었는데, 백제왕세자가 일부러 왜왕을 위하여 만들었으니 후세에 전하라." 칼날 일곱 개의 가지처럼 두 나라 사이로 뻗어나간 인연은, 이백 년이 훌쩍 지난 무왕의 시대에도 여전히 이어지고 있었던 것입니다.

구드래나루에서 배에 올랐던 박사와 승려들의 발걸음은 기록에 이름 몇 자로만 남아 있지만, 그들이 전한 책력과 의술과 경전은 왜국 아스카 문화의 밑거름이 되었습니다. 지금은 조용히 흐르는 백마강의 이 나루터가, 한때는 한 시대의 지식이 바다를 건너던 자리였습니다.', '[ Main Theme ] : The Golden Age of Baekje Culture
[ Sub-theme ] : At the height of King Mu''s reign, ships from Wa and China crowded into Gudeurae more than ever before. Scholars of the Five Classics, medicine, and calendrical science crossed from this harbor to Wa, planting the seeds of ancient Japanese culture.
[ Related Artifact ] : Replica of the Seven-Branched Sword

During the reign of King Mu, more ships than ever before passed through Gudeurae Harbor, the gateway to the Sabi capital. Envoy vessels and trading ships bound for China and Wa sailed up the Baekma River and docked at this harbor, and Baekje''s learning and craft traveled overseas along this same waterway.

The <Nihon Shoki> records an event from the tenth year of Empress Suiko, corresponding to 602, the third year of King Mu: "The Baekje monk Gwalleuk came and presented calendrical texts, books on astronomy and geography, and treatises on the arts of divination." Gwalleuk taught calendrical science, astronomy, and the occult arts to young students of Wa, each of whom, it is said, became a master in his own field. Even earlier, in the reigns of King Seong and King Wideok, scholars of the Five Classics, of medicine, and of divination had crossed the sea in turn, planting Confucian learning, medicine, and calculation on the shores of Wa.

The roots of this long exchange stretch back far earlier than King Mu''s era. The Seven-Branched Sword that Baekje once sent to the king of Wa bears this inscription: "There has never been a blade like this before. The crown prince of Baekje had it made especially for the king of Wa — let it be handed down to later generations." The bond that reached across the sea between the two kingdoms, branching like the sword''s seven blades, was still very much alive some two hundred years later, in the age of King Mu.

The scholars and monks who once boarded ships at Gudeurae Harbor survive in the records as little more than a handful of names, yet the calendars, medicine, and classics they carried became the foundation of Wa''s Asuka culture. This harbor along the now quietly flowing Baekma River was once the place where the knowledge of an entire era crossed the sea.', '[ 大主題 ] : 百済文化の全盛期
[ 小主題 ] : 武王の全盛期、クドゥレには倭と中国の船がかつてないほど多く出入りしました。五経博士・医博士・易博士がこの渡し場から倭へ渡り、日本古代文化の種をまきました
[ 関連遺物 ] : 七支刀のレプリカ

武王が治めていた時代、泗沘の玄関口であったクドゥレ渡し場には、かつてないほど多くの船が出入りしました。中国や倭を行き来する使者の船や商船が白馬江をさかのぼってこの渡し場に着き、百済の学問や技術はこの水路を通じて海の向こうへと伝えられました。

<日本書紀>は推古天皇十年、すなわち百済武王三年にあたる602年の出来事をこう記しています。「百済の僧・観勒が来て、暦の書物や天文・地理の書、そして遁甲方術の書を献上した。」観勒は倭国の若い学生たちに暦法や天文、方術をそれぞれ教え、彼らはのちにその分野で一家をなしたと伝えられています。これより先、聖王や威徳王の時代にも、五経博士や医博士、易博士が代わる代わる海を渡り、儒学や医術、算法を倭の地に植えつけていました。

この長きにわたる交流の根は、武王の時代よりもはるかに遡ります。百済が倭王に贈った七支刀には、このような銘文が刻まれています。「これまでこのような刀はなかった。百済の王世子が、わざわざ倭王のために作らせたものである。後世に伝えよ。」刀身の七つの枝のように両国の間に伸びていったこの縁は、二百年余りを経た武王の時代にも、なお生き続けていたのです。

クドゥレ渡し場から船に乗り込んだ博士や僧侶たちの足跡は、記録の上ではわずかな名前としてしか残っていませんが、彼らが伝えた暦や医術、経典は倭国の飛鳥文化の礎となりました。今は静かに流れる白馬江のこの渡し場は、かつて一つの時代の知が海を渡っていった場所だったのです。', '[ 主题 ] : 百济文化鼎盛期
[ 子主题 ] : 武王鼎盛时期,来自倭国与中国的船只前所未有地频繁往来于九德浦。五经博士、医博士、易博士从这处渡口远渡倭国,播下了日本古代文化的种子
[ 关联文物 ] : 七支刀复制品

武王在位期间,作为泗沘都城门户的九德浦迎来了比以往任何时候都多的船只。往来于中国与倭国的使船、商船沿白马江而上,停靠在这处渡口,百济的学问与技艺也沿着这条水路传向海外。

《日本书纪》记载了推古天皇十年,即百济武王三年、公元602年发生的一件事:"百济僧人观勒来朝,献上历书及天文、地理之书,并遁甲方术之书。"观勒将历法、天文与方术分别传授给倭国的青年学生,据说他们各自在其领域中自成一家。更早之前,圣王与威德王时期,五经博士、医博士、易博士也曾轮流渡海,将儒学、医术与算法播撒在倭国的土地上。

这段悠久交流的根源,要追溯到远早于武王时代的岁月。百济曾赠予倭王的七支刀上镌刻着这样的铭文:"此前从未有过这样的刀,百济王世子特意为倭王打造,愿传于后世。"如同刀身七枝般向两国间伸展的这段情谊,直到两百多年后的武王时代,依然延续不绝。

那些曾在九德浦登船的博士与僧人,如今只在史册中留下寥寥数字姓名,但他们所传授的历法、医术与经典,却成为倭国飞鸟文化的基石。如今静静流淌的白马江渡口,曾是一个时代的知识远渡重洋的地方。'),
(19, 1, 'SPECIAL', 7, 7, '황산벌 전투와 최후의 방어', NULL, NULL, NULL, '[ 대주제 ] : 황산벌 전투와 최후의 방어
[ 소주제 ] : 660년 7월, 황산벌 패전 소식이 왕궁에 닿다. 성충의 마지막 말이 떠올랐지만 이미 늦었다. 의자왕이 사비를 버리고 웅진으로 피신하다
[ 연계인물 ] : 의자왕

660년보다 4년 앞선 656년, 좌평 성충은 의자왕에게 간언하다가 옥에 갇혔습니다. 굶주려 죽음을 앞둔 그는 마지막 상소를 올렸습니다. <삼국사기>는 이렇게 기록합니다. "충신은 죽어도 임금을 잊지 않는 것이니 원컨대 한 말씀 올리고 죽겠습니다. 신이 늘 시세의 변화를 살펴보건대 반드시 전쟁이 있을 것입니다. 만약 다른 나라의 군사가 쳐들어오거든, 육로로는 탄현을 넘지 못하게 하고 수군은 기벌포 언덕에 들어오지 못하게 해야 합니다." 왕은 이 말을 듣지 않았고, 성충은 그대로 세상을 떠났습니다.

4년 뒤인 660년 7월, 나당연합군이 정말로 탄현과 백강을 넘어 밀려들었습니다. 계백의 결사대가 황산벌에서 무너졌다는 소식이 사비의 왕궁에 닿았을 때, <삼국사기>는 의자왕의 심정을 이렇게 전합니다. "성충의 말을 들어주지 않아 이 지경에 이른 것을 후회한다." 그러나 후회는 이미 늦은 것이었습니다.

관북리 왕궁의 대신들이 술렁이는 사이, 나당연합군은 이미 사비성 삼십 리 밖까지 다가와 있었습니다. 의자왕은 결국 태자와 함께 왕궁을 뒤로하고 웅진성으로 피신했습니다. 백 년 넘게 이어온 사비 시대 왕궁이, 왕도 없이 성문을 열게 되는 순간이었습니다.

관북리에 남은 왕궁터의 주춧돌은 그날의 다급함을 말이 없이 지켜보았을 것입니다. 옥중에서 죽어가며 남긴 한 신하의 경고와, 그 말을 뒤늦게 떠올린 왕의 후회는, 이 왕궁이 겪은 마지막 여름의 가장 무거운 기록으로 남아 있습니다.', '[ Main Theme ] : The Battle of Hwangsanbeol and the Last Stand
[ Sub-theme ] : In July 660, news of the defeat at Hwangsanbeol reached the royal palace. Seongchung''s final words came to mind, but it was already too late. King Uija abandoned Sabi and fled to Ungjin.
[ Related Figure ] : King Uija

Four years before that day, in 656, the chief minister Seongchung was imprisoned after remonstrating with King Uija. Facing death by starvation, he submitted one final memorial. The <Samguk Sagi> records: "A loyal subject does not forget his king even in death; I wish to offer one last word before I die. I have long watched the shifting tides of the times, and war will surely come. If the armies of another country invade, do not let them cross Tanhyeon Pass by land, and do not let their navy enter the shores of Gibeolpo." The king did not heed these words, and Seongchung died soon after.

Four years later, in July 660, the allied Silla-Tang forces did exactly as Seongchung had warned, crossing both Tanhyeon Pass and the Baekgang River. When news reached the royal palace at Sabi that Gyebaek''s elite corps had fallen at Hwangsanbeol, the <Samguk Sagi> records King Uija''s response: "He regretted that, by not heeding Seongchung''s words, things had come to this." But the regret came too late.

As the ministers at the Gwanbuk-ri palace fell into turmoil, the allied forces had already advanced to within thirty li of Sabi Fortress. King Uija ultimately left the palace behind with the crown prince and fled to Ungjin Fortress. It was the moment the royal palace of more than a century of the Sabi era opened its gates without its king.

The foundation stones that remain at the Gwanbuk-ri palace site silently witnessed the urgency of that day. The warning a minister left behind as he died in prison, and the king''s regret at recalling it too late, remain as the heaviest record of the palace''s final summer.', '[ 大主題 ] : 黄山原の戦いと最後の防衛
[ 小主題 ] : 660年7月、黄山原敗戦の知らせが王宮に届きました。成忠の最期の言葉が思い出されましたが、すでに遅すぎました。義慈王は泗沘を捨て、熊津へと逃れました
[ 関連人物 ] : 義慈王

その4年前、656年のこと。佐平・成忠は義慈王を諫めたことで獄に投じられました。餓死を前にした彼は、最後の上奏文を捧げました。<三国史記>はこう記しています。「忠臣は死しても君を忘れぬものです。どうか一言申し上げてから死にとうございます。私は常に時勢の変化を見てまいりましたが、必ず戦が起こるでしょう。もし他国の軍が攻めてきたなら、陸路では炭峴を越えさせず、水軍は伎伐浦の岸に入れてはなりません。」王はこの言葉に耳を貸さず、成忠はほどなく世を去りました。

それから4年後の660年7月、羅・唐連合軍はまさに成忠の警告どおり、炭峴と白江の両方を越えて押し寄せました。階伯の決死隊が黄山の野で敗れたという知らせが泗沘の王宮に届いたとき、<三国史記>は義慈王の心境をこう伝えています。「成忠の言葉を聞き入れなかったために、この事態に至ったことを悔いた。」しかし、その後悔はすでに遅すぎました。

官北里の王宮で臣下たちが動揺する中、羅・唐連合軍はすでに泗沘城の三十里外まで迫っていました。義慈王はついに太子とともに王宮を後にし、熊津城へと逃れました。百年以上続いた泗沘時代の王宮が、王のいないまま城門を開くことになった瞬間でした。

官北里に残る王宮跡の礎石は、その日の慌ただしさを言葉なく見つめていたことでしょう。獄中で死にゆく臣下が残した警告と、それを遅れて思い出した王の後悔は、この王宮が迎えた最後の夏のもっとも重い記録として残っています。', '[ 主题 ] : 黄山之战与最后的防御
[ 子主题 ] : 公元660年七月,黄山之败的消息传到王宫。成忠的临终遗言此刻浮现,却为时已晚。义慈王放弃泗沘,逃往熊津
[ 关联人物 ] : 义慈王

早在四年前的656年,佐平成忠因直谏义慈王而被囚入狱。临近饿死之际,他呈上了最后一份奏疏。《三国史记》记载:"忠臣死不忘君,愿一言而死。臣常观时察变,必有兵革之事。若他国兵来,陆路不使过炭岘,水军不使入伎伐浦之岸。"义慈王未曾采纳这番话,成忠不久便离世。

四年之后的660年七月,罗唐联军果然如成忠所言,越过了炭岘与白江。当阶伯敢死队在黄山之野溃败的消息传到泗沘王宫时,《三国史记》记载了义慈王的心情:"悔不用成忠之言,以至于此。"然而悔悟已经太迟。

官北里王宫中的大臣们尚在惊慌失措之际,罗唐联军已逼近泗沘城外三十里。义慈王最终携太子离开王宫,逃往熊津城。延续百余年的泗沘王宫,就此在没有国王的情况下敞开了城门。

如今官北里王宫遗址残存的础石,默默见证了那一天的仓皇。一位大臣临死前留下的警告,与国王迟来的悔悟,共同成为这座王宫最后一个夏天最沉重的记录。'),
(20, 5, 'SPECIAL', 7, 7, '황산벌 전투와 최후의 방어', NULL, NULL, NULL, '[ 대주제 ] : 황산벌 전투와 최후의 방어
[ 소주제 ] : 660년 7월, 계백이 결사대 5천을 이끌고 이 성문을 나서다. 출전 전날 밤 가족을 직접 죽이고 떠난 장군. 돌아오지 못할 것을 알았다
[ 연계인물 ] : 계백

사비도성을 둘러싼 부여나성은 538년 무렵, 백제가 웅진에서 사비로 도읍을 옮기며 쌓은 방어 시설입니다. 둘레 6킬로미터가 넘는 이 외곽성은 동아시아에서도 이른 시기에 세워진 나성으로 꼽힙니다. 그러나 660년 7월, 이 성문은 백제 역사상 가장 무거운 발걸음을 배웅하게 됩니다.

나당연합군 5만여 명이 탄현과 백강을 향해 밀려들자, 백제는 계백을 장군으로 세워 결사대 5천을 내보냈습니다. <삼국사기> 계백전은 출전을 앞둔 그의 결심을 이렇게 전합니다. "한 나라의 힘으로 나·당의 큰 군대를 당하니 나라의 존망을 알 수 없다. 내 처자가 잡혀 노비가 될지도 모르니 살아서 욕보는 것이 흔쾌히 죽어 버리는 것만 같지 못하다." 계백은 그 밤, 스스로 처자를 죽이고 성문을 나섰습니다. 돌아올 자리를 남겨두지 않은 걸음이었습니다.

황산벌에 이른 계백은 세 개의 진영을 세우고 병사들 앞에서 다시 한번 외쳤습니다. <삼국사기>는 그 말도 함께 기록합니다. "옛날 월왕 구천은 5천 명으로 오왕 부차의 70만 대군을 무찔렀다. 오늘 마땅히 각자 분전해 승리를 거두어 나라의 은혜에 보답하라." 결사대는 이 말대로 싸워, 처음 네 번의 전투에서 모두 신라군을 물리쳤습니다.

그러나 다섯 번째 싸움에서 병력의 차이는 끝내 좁혀지지 않았습니다. 계백과 결사대는 황산벌에서 최후를 맞았고, 사비성은 이내 나당연합군 앞에 무너졌습니다.

지금은 성벽의 흔적만 낮게 남은 부여나성이지만, 그 성문 하나를 나섰던 5천 걸음은 백제가 마지막까지 지키려 했던 것이 무엇이었는지를 여전히 말해주고 있습니다.', '[ Main Theme ] : The Battle of Hwangsanbeol and the Last Stand
[ Sub-theme ] : In July 660, General Gyebaek led five thousand elite troops out through this gate. The night before departing, he killed his own family with his own hands. He knew he would not return.
[ Related Figure ] : General Gyebaek

Around 538, as Baekje moved its capital from Ungjin to Sabi, it built the Buyeo Naseong, an outer rampart encircling the new capital. Stretching more than six kilometers, this fortification is counted among the earliest outer walls built anywhere in East Asia. But on a day in July 660, this very gate saw off what may be the heaviest footsteps in Baekje''s history.

As the allied Silla-Tang forces, some fifty thousand strong, pressed toward Tanhyeon Pass and the Baekgang River, Baekje appointed Gyebaek as general and sent out five thousand elite soldiers, a corps resolved to die. The <Samguk Sagi>, in its biography of Gyebaek, records his resolve before departure: "With the strength of a single kingdom, we face the great armies of Silla and Tang, and the survival of our nation cannot be known. I fear my wife and children may be captured and made slaves — better to die swiftly than to live in disgrace." That night, Gyebaek killed his own wife and children with his own hands before marching out through the gate. It was a departure that left no place to return to.

Reaching Hwangsanbeol, Gyebaek set up three camps and addressed his soldiers once more. The <Samguk Sagi> records these words as well: "Long ago, King Goujian of Yue defeated the seven-hundred-thousand-strong army of King Fuchai of Wu with only five thousand men. Today, each of you must fight with all your strength and win, to repay the grace of our nation." True to these words, the elite corps fought and drove back the Silla forces in each of the first four engagements.

But in the fifth battle, the gap in numbers could not be closed. Gyebaek and his five thousand met their end at Hwangsanbeol, and soon after, the Sabi capital fell before the allied forces.

Today, only low traces of the wall remain at Buyeo Naseong, but the five thousand steps that once passed through this single gate still speak of what Baekje tried to protect until the very end.', '[ 大主題 ] : 黄山原の戦いと最後の防衛
[ 小主題 ] : 660年7月、階伯が決死隊五千を率いてこの城門を出ました。出陣前夜、自らの手で家族を手にかけた将軍。二度と戻れないことを知っていました
[ 関連人物 ] : 階伯

538年頃、百済が熊津から泗沘へ都を移す際に築かれたのが、都を取り囲む外郭城・扶余羅城です。全長六キロメートルを超えるこの城壁は、東アジアでも早い時期に築かれた羅城の一つに数えられています。しかし660年7月のある日、この城門は百済史上もっとも重い足取りを見送ることになります。

新羅・唐の連合軍およそ五万が炭峴と白江へと迫る中、百済は階伯を将軍に任じ、決死隊五千を送り出しました。<三国史記>階伯伝は、出陣を前にした彼の決意をこう伝えています。「一国の力をもって羅・唐の大軍に当たれば、国の存亡すら知れぬ。わが妻子が捕らわれて奴婢となるやもしれぬ。生きて辱めを受けるより、いっそ死んだほうがよい。」その夜、階伯は自らの手で妻子を手にかけ、城門を出ました。戻る場所を残さぬ出陣でした。

黄山の野に至った階伯は三つの陣を構え、兵たちに再び語りかけました。<三国史記>はその言葉も記しています。「昔、越王勾践は五千の兵で呉王夫差の七十万の大軍を破った。今日、各々奮い立って勝利を収め、国の恩に報いよ。」決死隊はその言葉のとおりに戦い、最初の四度の戦いではことごとく新羅軍を退けました。

しかし五度目の戦いで、兵力の差はついに埋まりませんでした。階伯と決死隊は黄山の野で最期を迎え、泗沘城もほどなくして羅・唐連合軍の前に陥落しました。

今では城壁の跡だけが低く残る扶余羅城ですが、かつてその城門をくぐって出ていった五千の足音は、百済が最後まで守ろうとしたものが何であったかを、今なお物語っています。', '[ 主题 ] : 黄山之战与最后的防御
[ 子主题 ] : 公元660年七月,阶伯率领五千名敢死队士兵走出这座城门。出征前夜,他亲手杀死了自己的家人。他知道自己不会再回来
[ 关联人物 ] : 阶伯

公元538年前后,百济将都城从熊津迁往泗沘之际,修筑了环绕新都的外郭城——扶余罗城。这座周长超过六公里的外郭城,是东亚地区较早修建的罗城之一。然而,公元660年七月的这一天,这座城门送走了百济历史上或许最沉重的脚步。

当罗唐联军约五万大军向炭岘与白江逼近之际,百济任命阶伯为将,派出五千名敢死队士兵。《三国史记·阶伯传》记载了他出征前的决心:"以一国之力,当罗唐之大军,国之存亡未可知也。恐吾妻孥被虏为奴婢,与其生辱,不若死快。"当夜,阶伯亲手杀死了自己的妻儿,而后走出城门。这是一次不留归路的出征。

抵达黄山之野后,阶伯设下三处营寨,再次对将士训话。《三国史记》同样记录下这段话:"昔者越王勾践以五千人,大破吴王夫差七十万大军。今日诸君当各自奋战,克敌制胜,以报国恩。"敢死队果然不负此言,在最初的四次交锋中接连击退新罗军。

然而到了第五场战斗,兵力悬殊终究无法弥补。阶伯与五千敢死队将士战死于黄山之野,不久之后,泗沘都城也在罗唐联军面前陷落。

如今的扶余罗城,城墙只余低矮的遗迹,但当年从这座城门走出的五千步伐,至今仍在诉说着百济至死守护的究竟是什么。'),
(21, 7, 'SPECIAL', 7, 7, '황산벌 전투와 최후의 방어', NULL, NULL, NULL, '[ 대주제 ] : 황산벌 전투와 최후의 방어
[ 소주제 ] : 660년 7월, 마지막 정사암 회의. 나당연합군이 밀려온다는 소식에 귀족들이 모였지만 손쓸 수 없었다. 122년 정사암 회의의 마지막 날
[ 연계유물 ] : 백제 제기 모형

백마강 상류, 부여 규암면의 바위 절벽에는 정사암이라 불리는 큰 바위가 있습니다. <삼국유사> 남부여조는 이 바위의 쓰임을 이렇게 전합니다. "호암사에는 정사암이 있다. 국가에서 장차 재상을 의논할 때에 뽑을 만한 사람 서너 명의 이름을 써서 상자에 넣고 봉하여 바위 위에 두었다가, 얼마 후에 열어 보아 이름 위에 도장이 찍힌 자국이 있는 사람을 재상으로 삼았기 때문에 그렇게 이름하였다." 538년 사비 천도 이후 백제의 귀족들은 나라의 중대사를 이 바위 앞에서 논의해 왔습니다.

660년 7월, 나당연합군이 탄현과 백강을 넘었다는 소식과 계백의 결사대가 황산벌에서 무너졌다는 소식이 잇따라 전해졌습니다. 귀족들은 다시 한번 정사암에 모였을 것입니다. 그러나 이번에는 재상의 이름을 봉하는 대신, 무너져가는 나라를 어떻게 지킬 것인지를 의논해야 했습니다. 이미 사비성 삼십 리 밖까지 다가온 적 앞에서, 회의는 아무런 답도 내놓지 못했습니다.

122년 전 성왕이 사비로 도읍을 옮긴 그해부터 이어져 온 정사암 회의는, 그렇게 마지막 논의를 끝으로 역사 속에 잠겼습니다. 귀족들이 조상에게 나라의 안녕을 빌며 올렸을 제기들은 이제 그 쓰임을 다했습니다. 오늘날 남은 백제 제기의 모습에는, 국운을 두고 마지막까지 머리를 맞댔던 이들의 간절함이 어렴풋이 남아 있습니다.

강물을 내려다보는 천정대의 바위는 말이 없지만, 122년 동안 이 자리에서 오갔던 논의와 그 마지막 순간을 여전히 등에 지고 있습니다.', '[ Main Theme ] : The Battle of Hwangsanbeol and the Last Stand
[ Sub-theme ] : In July 660, the last meeting at Jeongsaam. Nobles gathered upon hearing that the allied Silla-Tang forces were approaching, but there was nothing left to be done. The final day of one hundred twenty-two years of Jeongsaam councils.
[ Related Artifact ] : Replica of Baekje Ritual Vessels

Along the upper reaches of the Baekma River, on a rocky cliff in Gyuam-myeon, Buyeo, stands a great boulder known as Jeongsaam. The <Samguk Yusa>, in its account of Nambuyeo, records its use: "At Hoamsa Temple there is Jeongsaam. Whenever the state was about to deliberate on a chief minister, the names of three or four candidates would be written down, sealed in a box, and placed atop the rock. After a while it would be opened, and whoever bore a mark of the seal above his name was made minister — hence the name." From the move of the capital to Sabi in 538 onward, Baekje''s nobles gathered before this rock to discuss the great affairs of the state.

In July 660, word arrived one after another that the allied Silla-Tang forces had crossed both Tanhyeon Pass and the Baekgang River, and that Gyebaek''s elite corps had fallen at Hwangsanbeol. The nobles are likely to have gathered once more at Jeongsaam. But this time, instead of sealing away the name of a new minister, they had to discuss how to save a kingdom already collapsing. With the enemy already within thirty li of Sabi Fortress, the council could offer no answer at all.

The tradition of the Jeongsaam council, carried on ever since King Seong moved the capital to Sabi one hundred twenty-two years earlier, sank into history after this final discussion. The ritual vessels the nobles once raised in prayer for the nation''s peace had, by then, served their purpose. In the Baekje ritual vessels that survive today lingers a faint trace of the desperation of those who, until the very end, put their heads together over the fate of their kingdom.

The rock of Cheonjeongdae, looking down over the river, remains silent, yet it still carries on its back the discussions that passed here for one hundred twenty-two years, and the final moment among them.', '[ 大主題 ] : 黄山原の戦いと最後の防衛
[ 小主題 ] : 660年7月、最後の政事巌会議。羅・唐連合軍が迫るという知らせに貴族たちが集まりましたが、なすすべがありませんでした。122年続いた政事巌会議、最後の日です
[ 関連遺物 ] : 百済祭器のレプリカ

白馬江の上流、扶余郡窺岩面の岩壁に、政事巌と呼ばれる大きな岩があります。<三国遺事>南扶余条は、この岩の使われ方をこう伝えています。「虎岩寺に政事巌がある。国家が宰相を議論しようとするとき、候補者三、四名の名を書き、箱に封じて岩の上に置き、しばらくして開けて見て、名の上に印の跡がある者を宰相とした。そのためこう名づけられた。」538年の泗沘遷都以来、百済の貴族たちはこの岩の前で国の重大事を議論してきました。

660年7月、羅・唐連合軍が炭峴と白江を越えたという知らせと、階伯の決死隊が黄山の野で敗れたという知らせが相次いで届きました。貴族たちはおそらく再びこの政事巌に集まったことでしょう。しかし今度は、新たな宰相の名を封じるのではなく、崩れゆく国をいかに守るかを議論せねばなりませんでした。すでに泗沘城の三十里外まで迫っていた敵を前に、会議は何の答えも出せませんでした。

122年前、聖王が泗沘に都を移したその年から続いてきた政事巌会議の伝統は、この最後の議論をもって歴史の中に沈みました。貴族たちが国の安寧を祈って捧げた祭器は、もはやその役目を終えていました。今に伝わる百済の祭器の姿には、最後まで国の行く末を案じて頭を寄せ合った人々の切なる思いが、ほのかに宿っています。

川を見下ろす天政台の岩は言葉を発しませんが、122年にわたってここで交わされた議論と、その最後の瞬間を、今もその背に負い続けています。', '[ 主题 ] : 黄山之战与最后的防御
[ 子主题 ] : 公元660年七月,最后一次政事岩会议。听闻罗唐联军逼近的消息,贵族们聚集于此,却已无计可施。这是持续122年的政事岩会议的最后一天
[ 关联文物 ] : 百济祭器复制品

白马江上游,扶余郡窥岩面的岩壁上,矗立着一块被称为"政事岩"的巨石。《三国遗事》南扶余条记载了它的用途:"虎岩寺有政事岩。国家将议宰相之时,书写候选者三四人之名,封于函中置于岩上,须臾取而视之,名上有印迹者立为宰相,故以此名之。"自公元538年迁都泗沘以来,百济的贵族们便一直在这块岩石前商议国家大事。

公元660年七月,罗唐联军越过炭岘与白江的消息,以及阶伯敢死队在黄山之野溃败的消息接连传来。贵族们想必又一次聚集在政事岩前。然而这一次,他们不是要封存宰相人选的姓名,而是要商讨如何拯救这个正在崩溃的国家。面对已逼近泗沘城外三十里的敌军,这场会议未能给出任何答案。

自122年前圣王迁都泗沘那年延续至今的政事岩会议传统,就在这最后一次讨论之后,沉入了历史。贵族们曾为祈求国家安宁而举起的祭器,至此完成了它们的使命。在如今传世的百济祭器之中,仍隐约留存着那些直至最后一刻仍在为国运殚精竭虑之人的恳切心愿。

俯瞰江水的天政台岩石默然无语,却依然背负着122年间在此往来的议论,以及那最后的一刻。'),
(22, 12, 'SPECIAL', 7, 7, '황산벌 전투와 최후의 방어', NULL, NULL, NULL, '[ 대주제 ] : 황산벌 전투와 최후의 방어
[ 소주제 ] : 660년 7월, 전란의 소식이 들려오다. 승려들이 불상과 사리를 어디에 숨길지 논의하기 시작하다. 한 달 뒤 벌어질 일을 아직 아무도 몰랐다
[ 연계유물 ] : 금동관음보살입상

660년 7월, 백마강 기슭의 절들에도 전란의 소식이 전해졌습니다. 나당연합군 5만여 명이 탄현과 백강을 넘었고, 계백이 이끈 결사대 5천이 황산벌로 떠났다는 소식이었습니다. <삼국사기>는 그해의 정세를 이렇게 전합니다. "당나라 군사는 조수가 밀려오는 기회를 타고 배를 잇대어 북을 치고 떠들면서 들어오고, 소정방은 보병과 기병을 거느리고 곧장 도성 삼십 리 밖까지 와서 멈추었다." 아직 사비성이 무너지기 한 달 전이었지만, 절의 승려들은 심상치 않은 공기를 느꼈을 것입니다.

이 무렵 백마강 건너 규암 땅의 한 절에서는, 모셔온 불상과 사리를 지키기 위한 결정이 내려졌던 것으로 보입니다. 훗날 1907년, 규암면의 옛 절터에서 한 농부가 땅에 묻힌 무쇠솥을 발견했습니다. 솥 안에는 한 쌍의 금동관음보살입상이 고이 담겨 있었습니다. 전쟁의 약탈을 피해 승려나 신도가 급히 땅에 묻어 둔 것이라는 해석이 지금까지 이어지고 있습니다.

한 달 뒤 사비성이 함락되고 왕과 백성이 당으로 끌려갈 것을, 그 여름의 승려들은 아직 알지 못했습니다. 다만 심상치 않은 소식 앞에서, 모실 수 있는 것을 지키려는 마음만은 분명했을 것입니다.

무쇠솥 속에서 천삼백 년을 잠들어 있던 관음보살상의 온화한 미소는, 그 절박했던 여름의 마음을 오늘까지 고스란히 전하고 있습니다.', '[ Main Theme ] : The Battle of Hwangsanbeol and the Last Stand
[ Sub-theme ] : In July 660, news of war began to spread. Monks started discussing where to hide the Buddha statues and relics. No one yet knew what would happen a month later.
[ Related Artifact ] : Gilt-bronze Standing Avalokiteshvara Bodhisattva

In July 660, news of war reached even the temples along the banks of the Baekma River. Word came that some fifty thousand allied Silla-Tang troops had crossed both Tanhyeon Pass and the Baekgang River, and that Gyebaek''s five-thousand-strong elite corps had set out for Hwangsanbeol. The <Samguk Sagi> describes the situation that year: "Riding the incoming tide, the Tang ships advanced bow to stern, beating drums and raising cries, while Su Dingfang led his infantry and cavalry to a halt just thirty li outside the capital''s outer wall." Sabi Fortress would not fall for another month, but the monks of these temples must already have sensed that something was deeply wrong.

Around this time, at a temple across the Baekma River in Gyuam, a decision seems to have been made to protect the Buddha statues and relics kept there. Later, in 1907, a farmer discovered an iron cauldron buried in the ground at the site of an old temple in Gyuam. Inside lay a pair of gilt-bronze standing Avalokiteshvara statues, carefully placed. The interpretation that has endured to this day is that monks or believers hastily buried them to protect them from wartime plunder.

That summer, the monks did not yet know that Sabi Fortress would fall a month later, and that the king and his people would be taken away to Tang. But faced with troubling news, their determination to protect what they could must already have been clear.

Having slept for some thirteen hundred years inside that iron cauldron, the gentle smile of the Avalokiteshvara statue still carries, to this day, the anxious devotion of that desperate summer.', '[ 大主題 ] : 黄山原の戦いと最後の防衛
[ 小主題 ] : 660年7月、戦乱の知らせが届きました。僧侶たちは仏像と舎利をどこに隠すか話し合い始めました。一か月後に起こることを、まだ誰も知りませんでした
[ 関連遺物 ] : 金銅観音菩薩立像

660年7月、白馬江のほとりの寺々にも戦乱の知らせが届きました。羅・唐連合軍およそ五万が炭峴と白江の両方を越え、階伯率いる決死隊五千が黄山の野へと向かったという知らせでした。<三国史記>はその年の情勢をこう伝えています。「唐軍は潮の満ちる機に乗じて船を連ね、太鼓を打ち鳴らしながら進み、蘇定方は歩兵と騎兵を率いてそのまま都城の外三十里の地点で止まった。」泗沘城が陥落するまでまだ一か月あったものの、寺の僧侶たちはただならぬ空気をすでに感じ取っていたことでしょう。

このころ、白馬江の対岸、窺岩の地にあった一つの寺では、祀っていた仏像と舎利を守るための決断が下されたと見られています。のちの1907年、窺岩面の古い寺跡で、ある農夫が地中に埋められた鉄釜を発見しました。釜の中には一対の金銅観音菩薩立像が丁重に納められていました。戦乱による略奪を避けるため、僧侶か信徒が急いで土中に埋めたのだろうという解釈が、今日まで受け継がれています。

その夏の僧侶たちは、一か月後に泗沘城が陥落し、王と民が唐へ連れ去られることを、まだ知りませんでした。しかし、ただならぬ知らせを前に、守れるものを守ろうとする心だけは、すでに定まっていたはずです。

鉄釜の中でおよそ千三百年眠っていた観音菩薩像の穏やかな微笑みは、あの切迫した夏の心を、今日まで変わらず伝えています。', '[ 主题 ] : 黄山之战与最后的防御
[ 子主题 ] : 公元660年七月,战乱的消息传来。僧人们开始商议该将佛像与舍利藏于何处。一个月后将发生的事,当时无人知晓
[ 关联文物 ] : 金铜观音菩萨立像

公元660年七月,白马江畔的寺院也传来了战乱的消息。罗唐联军约五万人已越过炭岘与白江,阶伯率领的五千敢死队也已奔赴黄山之野。《三国史记》如此描述那一年的形势:"唐军趁潮水涌来之机,战船首尾相接,擂鼓呐喊而进,苏定方率步骑直抵都城外三十里方才驻扎。"距泗沘城陷落尚有一个月,但寺中的僧人们想必已经察觉到了不寻常的气氛。

大约就在这时,白马江对岸窥岩地区的一座寺院,似乎做出了保护所供奉佛像与舍利的决定。后来在1907年,一位农夫在窥岩面的古寺遗址中发现了一口埋在地下的铁釜。釜中妥善安放着一对金铜观音菩萨立像。时至今日,人们仍普遍认为,这是僧人或信众为躲避战乱掠夺而仓促埋藏的。

那年夏天的僧人们,尚不知道一个月后泗沘城将会陷落,国王与百姓将被押往唐朝。但面对不祥的消息,他们想要守护心中所奉之物的心意,想必早已坚定。

在铁釜中沉睡了约一千三百年的观音菩萨像,那温和的微笑,至今仍完整地传递着那个焦灼夏天里的心意。'),
(23, 13, 'SPECIAL', 7, 7, '황산벌 전투와 최후의 방어', NULL, NULL, NULL, '[ 대주제 ] : 황산벌 전투와 최후의 방어
[ 소주제 ] : 660년 7월, 당나라 수군 13만이 백강으로 진입하다. 교류의 항구가 침략의 물길이 되다
[ 연계유물 ] : 쇠화살촉

오랜 세월 구드래나루는 중국과 왜를 잇는 교류의 항구였습니다. 그러나 660년 7월, 이 물길은 전혀 다른 얼굴로 백제 앞에 나타났습니다.

<삼국사기>는 그해의 일을 이렇게 기록합니다. "고종이 소정방을 신구도행군대총관으로 삼아 좌효위장군 유백영, 우무위장군 풍사귀, 좌효위장군 방효공을 거느리고 군사 13만 명을 통솔하여 와서 정복하게 하였다." 소정방의 함대는 산둥반도의 성산을 떠나 바다를 건너 덕물도에 이르렀고, 이어 백마강 하구를 거슬러 올라 사비를 향했습니다. 늘 사신선과 상선이 오가던 이 물길을, 이번에는 13만 대군을 실은 전선이 가득 메웠습니다.

백제도 강 입구를 지키려 했습니다. <삼국사기>는 이렇게 전합니다. "백제가 강 입구에 의지하여 방어했지만 소정방은 나아가 격파하였다. 우리 군사들이 모두 나가서 싸웠으나 다시 패배하여, 사망자가 1만여 명에 달하였다." 조수를 타고 밀려든 당의 배들은 북을 치며 강을 거슬렀고, 저지선은 그대로 무너졌습니다.

사비도성 일대에서는 지금도 그날의 흔적으로 짐작되는 쇠화살촉이 발굴됩니다. 사신을 태우던 배와 상인의 짐을 실어 나르던 같은 물길 위에서, 이제는 화살이 강물을 갈랐습니다. 교류의 항구였던 구드래나루는 그렇게 침략의 관문이 되었습니다.

지금은 다시 평온히 흐르는 백마강이지만, 강바닥 어딘가에 남아 있을 녹슨 화살촉은 13만 대군이 밀려들던 그해 여름을 여전히 기억하고 있을 것입니다.', '[ Main Theme ] : The Battle of Hwangsanbeol and the Last Stand
[ Sub-theme ] : In July 660, one hundred thirty thousand Tang naval troops entered the Baekgang River. A harbor of exchange became a waterway of invasion.
[ Related Artifact ] : Iron Arrowhead

For generations, Gudeurae Harbor had been a port of exchange linking Baekje to China and Wa. But in July 660, this same waterway showed Baekje an entirely different face.

The <Samguk Sagi> records the events of that year: "Emperor Gaozong appointed Su Dingfang as Grand Marshal of the Singuido Expeditionary Army, and, leading generals Liu Boying, Feng Shigui, and Pang Xiaogong along with an army of one hundred thirty thousand men, sent them to subjugate Baekje." Su Dingfang''s fleet set out from Chengshan on the Shandong Peninsula, crossed the sea to Deokmuldo Island, then sailed up the mouth of the Baekma River toward Sabi. The same waterway once filled with envoy ships and trading vessels was now crowded with warships carrying an army of one hundred thirty thousand.

Baekje tried to hold the mouth of the river. The <Samguk Sagi> records: "Baekje defended by relying on the river mouth, but Su Dingfang advanced and broke through. Our soldiers went out and fought with all their strength, but were defeated again, with the dead numbering more than ten thousand." Riding the incoming tide, the Tang ships pressed upstream beating their drums, and the defense line collapsed.

Even today, iron arrowheads believed to be traces of that day are excavated across the Sabi capital area. On the same waterway that once carried envoys and merchants'' goods, arrows now cut through the water. Gudeurae Harbor, once a port of exchange, had become a gateway of invasion.

The Baekma River flows peacefully again today, but somewhere beneath its riverbed, the rusted arrowheads that remain still carry the memory of the summer when an army of one hundred thirty thousand came pressing in.', '[ 大主題 ] : 黄山原の戦いと最後の防衛
[ 小主題 ] : 660年7月、唐の水軍13万が白江に進入しました。交流の港が侵略の水路となりました
[ 関連遺物 ] : 鉄鏃

長い年月、クドゥレ渡し場は中国と倭を結ぶ交流の港でした。しかし660年7月、この水路はまったく違う顔を百済の前に見せました。

<三国史記>はその年の出来事をこう記しています。「高宗は蘇定方を神丘道行軍大総管とし、左驍衛将軍・劉伯英、右武衛将軍・馮士貴、左驍衛将軍・龐孝公らを率いさせ、兵十三万を統べて征討に向かわせた。」蘇定方の艦隊は山東半島の成山を出て海を渡り、徳物島に至り、さらに白馬江の河口をさかのぼって泗沘へと向かいました。かつて使者の船や商船が行き交っていたこの水路は、このとき十三万の大軍を乗せた戦船で埋め尽くされました。

百済も川の入り口を守ろうとしました。<三国史記>はこう伝えています。「百済は川口を頼みに防いだが、蘇定方は進んでこれを撃破した。我が軍はことごとく出て戦ったが、再び敗れ、死者は一万余人に及んだ。」潮の満ちる機に乗じた唐の船団は太鼓を打ち鳴らしながら川をさかのぼり、防衛線はそのまま崩れました。

今も泗沘都城一帯では、その日の痕跡と考えられる鉄鏃が発掘されています。かつて使者や商人の荷を運んだ同じ水路の上を、今度は矢が切り裂きました。交流の港であったクドゥレ渡し場は、こうして侵略の玄関口となったのです。

今は再び穏やかに流れる白馬江ですが、川底のどこかに残る錆びた鏃は、十三万の大軍が押し寄せたあの夏を、今もなお記憶しているのかもしれません。', '[ 主题 ] : 黄山之战与最后的防御
[ 子主题 ] : 公元660年七月,唐朝水军十三万进入白江。曾经的交流港口变成了侵略的水路
[ 关联文物 ] : 铁箭镞

多少年来,九德浦一直是连接百济与中国、倭国的交流港口。然而公元660年七月,这条水路以截然不同的面貌出现在百济面前。

《三国史记》记载了那一年的事:"高宗以苏定方为神丘道行军大总管,率左骁卫将军刘伯英、右武卫将军冯士贵、左骁卫将军庞孝公等,统兵十三万,前来征讨。"苏定方的舰队从山东半岛的成山出发,渡海抵达德物岛,而后溯白马江口而上,直逼泗沘。这条曾经满载使船与商船的水路,此刻挤满了载着十三万大军的战船。

百济也曾试图守住江口。《三国史记》记载:"百济依恃江口据守,苏定方进兵击破之。我军皆出战,复败,死者万余人。"唐军趁潮水涌来之势,擂鼓溯江而上,防线随即崩溃。

如今,泗沘都城一带仍能发掘出被认为是那日遗留的铁箭镞。曾经承载使者与商人货物的同一条水路上,如今箭矢划破了江面。曾是交流港口的九德浦,就这样变成了侵略的门户。

如今白马江重归平静,但江底某处残留的锈蚀箭镞,或许仍铭记着那个十三万大军压境而来的夏天。'),
(24, 1, 'SPECIAL', 8, 9, '사비 함락과 백제 멸망', NULL, NULL, NULL, '[대주제] 사비 함락과 백제 멸망
[장소] 부소산성·관북리
[소주제] 660년 8월, 나당연합군이 사비성에 진입하다. 군창지에 불이 붙다
[연계 유물] 백제 제기 모형

538년, 백제 성왕은 수도를 웅진에서 사비로 옮겼습니다.
지금의 충청남도 부여.
백마강이 서쪽과 남쪽을 감싸 자연 해자를 이루는 이 땅을
성왕은 새로운 왕도로 삼았습니다.

사비도성은 정교하게 설계된 도시였습니다.
왕궁이 있는 관북리를 중심으로 동서남북으로 도로가 뻗어나갔고,
나성이 도성 전체를 감쌌습니다.

왕실에서는 하늘과 조상에게 제사를 올렸습니다.
삼족기, 기대, 고배.
세 개의 다리가 달린 삼족기는 제물을 담는 그릇이었고,
기대는 항아리를 높이 받쳐 하늘에 더 가까이 올리기 위한 받침이었습니다.
이 그릇들에 담겼던 것은 음식과 술만이 아니었습니다.
나라가 계속되기를 바라는 마음이 담겨 있었습니다.

122년 동안 이곳에서 제사가 올려졌습니다.
그리고 660년 8월, 그 122년이 끝났습니다.

《삼국사기》 〈백제본기〉는 기록합니다.
"소정방이 성 아래에 진을 치자 사비 사람들이 나와 항복했다."
웅진으로 피신했던 의자왕도 8월 18일 항복했습니다.

군창지에 불이 붙었습니다.
왕의 곳간에 쌓였던 것들이 연기가 되어 하늘로 올랐습니다.
부소산성 발굴에서 탄화된 쌀과 보리가 출토되었습니다.
누가 불을 질렀는지, 기록에 없습니다.

의자왕과 왕족, 신료 93명.
그리고 백성 1만 2천 807명.
이들은 당나라 배에 실려 낙양으로 끌려갔습니다.

제사 그릇은 남았습니다.
제사를 올릴 나라가 사라졌습니다.', '[Main Theme] The Fall of Sabi and the Collapse of Baekje
[Location] Busosanseong · Gwanbuk-ri
[Sub-theme] August 660 — The Silla-Tang forces enter Sabi. The granary burns.
[Related Artifact] Replica Baekje Ritual Vessels

In 538, King Seong of Baekje moved the capital from Ungjin to Sabi.
Present-day Buyeo, South Chungcheong Province.
The Baengmagang River wrapped around the west and south like a natural moat,
and King Seong chose this land as his new royal capital.

Sabi was a meticulously planned city.
Roads radiated in all four directions from the royal palace at Gwanbuk-ri,
and a great outer wall enclosed the entire capital.

The royal court offered rituals to the heavens and to its ancestors.
Samjokgi — vessels with three legs — held the offerings.
Gidae — pedestals — raised jars high, closer to the sky.
These vessels held more than food and wine.
They carried the hope that the kingdom would endure.

For 122 years, rituals were performed here.
And in August 660, those 122 years came to an end.

The Samguk Sagi, in the Baekje Annals, records:
"When Su Dingfang camped below the walls, the people of Sabi came out and surrendered."
King Uija, who had fled to Ungjin, surrendered on August 18.

The granary caught fire.
Everything stored in the royal warehouses rose into the sky as smoke.
Excavations at Busosanseong have uncovered charred grains of rice and barley.
Who set the fire, the records do not say.

King Uija, members of the royal family, 93 officials.
And 12,807 subjects.
They were loaded onto Tang ships and taken to Luoyang.

The ritual vessels remained.
The kingdom that had used them was gone.', '[大テーマ] 泗沘陥落と百済滅亡
[場所] 扶蘇山城・官北里
[小テーマ] 660年8月、羅唐連合軍が泗沘城に進入する。軍倉に火がつく。
[関連遺物] 百済祭器の模型

538年、百済の聖王は都を熊津から泗沘へ移しました。
現在の忠清南道・扶余。
白馬江が西と南を囲み、天然の堀をなすこの地を、
聖王は新たな王都として選びました。

泗沘都城は精緻に設計された都市でした。
王宮のある官北里を中心に四方へ道路が延び、
羅城が都城全体を取り囲みました。

王室は天と祖先に祭祀を行っていました。
三足器、器台、高杯——
三本足の三足器は祭物を盛る器であり、
器台は壺を高く持ち上げ、天に近づけるための台でした。
これらの器に込められていたのは、食物や酒だけではありません。
国が続くことを願う心が込められていました。

122年間、ここで祭祀が執り行われてきました。
そして660年8月、その122年が終わりました。

『三国史記』百済本紀はこう記しています。
「蘇定方が城下に陣を張ると、泗沘の人々が出て降伏した。」
熊津へ逃れていた義慈王も8月18日に降伏しました。

軍倉に火がつきました。
王の蔵に積み重ねられていたものが、煙となって空へ昇りました。
扶蘇山城の発掘調査で、炭化した米と麦が出土しています。
誰が火をつけたのか、記録には残っていません。

義慈王と王族、臣僚93名。
そして民12,807人。
彼らは唐の船に乗せられ、洛陽へ連れ去られました。

祭器は残りました。
祭器を使う国が、消えました。', '[主题] 泗沘陷落与百济灭亡
[地点] 扶苏山城·官北里
[副题] 公元660年8月，罗唐联军进入泗沘城，军仓起火
[相关文物] 百济祭器模型

538年，百济圣王将都城从熊津迁至泗沘。
即今日之忠清南道扶余。
白马江在西侧和南侧环绕，形成天然的护城河，
圣王选择这片土地作为新的王都。

泗沘都城是一座规划精密的城市。
以王宫所在的官北里为中心，道路向四方延伸，
都城全境由罗城环绕。

王室向天地与祖先行祭礼。
三足器、器台、高杯——
三足器是盛放祭品的器皿，
器台是将坛罐高高托起、使其更接近天空的底座。
这些器皿中盛放的，不只是食物和酒。
其中承载着祈愿国家永续的心意。

一百二十二年间，祭礼在此年年举行。
公元660年8月，那一百二十二年走到了尽头。

《三国史记》百济本纪记载：
"苏定方在城下扎营，泗沘百姓出城投降。"
逃往熊津的义慈王也于8月18日投降。

军仓起火了。
王室仓库中积存的一切，化作烟雾升上天空。
扶苏山城发掘中出土了炭化的稻米和大麦。
是谁放的火，史书没有记载。

义慈王与王族、臣僚九十三人，
以及百姓一万两千八百零七人，
被装上唐朝的船，押往洛阳。

祭器留了下来。
使用祭器的国家，消失了。'),
(25, 2, 'SPECIAL', 8, 9, '사비 함락과 백제 멸망', NULL, NULL, NULL, '[대주제] 사비 함락과 백제 멸망
[장소] 낙화암
[소주제] 660년 8월, 사비 함락 직전 이 절벽에서 벌어진 비극
[연계 유물] 쇠화살촉

660년 7월 9일, 나당연합군이 기벌포에 상륙했습니다.
당나라 소정방의 수군 13만, 신라 김유신의 육군 5만.
합쳐서 18만의 군대가 두 방향에서 사비를 향해 좁혀 들어왔습니다.

먼저 황산벌에서 전투가 벌어졌습니다.
백제의 계백 장군은 결사대 5천 명을 이끌고 나섰습니다.
《삼국사기》는 기록합니다. "계백은 출전 전 스스로 처자식을 죽였다."
살아서 노비가 되는 것보다 죽는 것이 낫다고 했습니다.
5천 대 5만. 네 번의 싸움에서 이겼지만, 다섯 번째에서 무너졌습니다.
황산벌이 뚫렸습니다.

길고 날카로운 쇠화살촉, 끝이 마름모꼴로 단련된 그 화살은
이 전장에서 쏘아졌습니다.
이 작은 쇠 조각 하나에도 660년 여름의 긴박함이 새겨져 있습니다.

8월 2일, 소정방의 수군이 백마강을 거슬러 올라왔습니다.
사비성 앞 강 언덕에서 전투가 벌어졌고, 백제군은 패했습니다.
8월 13일, 의자왕은 웅진성으로 피신했습니다.
사비에 남은 사람들은 싸우거나, 도망치거나, 항복해야 했습니다.

부소산성 서쪽 끝, 백마강 위에 솟은 이 절벽.
낙화암.
이곳에서 무슨 일이 일어났는지, 당시 기록은 전하지 않습니다.
《삼국사기》도, 《삼국유사》도 이 절벽에서의 사건을 기록하지 않았습니다.

"낙화암"이라는 이름은 고려시대 이후 붙여진 것입니다.
꽃이 떨어지듯 강으로 몸을 던진 사람들을 기억하기 위해.
그 사람들이 누구였는지, 몇 명이었는지, 아무것도 남아 있지 않습니다.

역사는 왕의 이름을, 장수의 이름을 기록했습니다.
쇠화살촉을 쏘았던 사람의 이름도, 이 절벽 끝에 섰던 사람의 이름도
기록하지 않았습니다.

백마강은 그날도 흘렀습니다.
지금도 흘러갑니다.
강은 모든 것을 보았지만, 아무것도 말하지 않습니다.', '[Main Theme] The Fall of Sabi and the Collapse of Baekje
[Location] Nakhwaam (Rock of Falling Flowers)
[Sub-theme] August 660 — The tragedy that unfolded on this cliff just before the fall of Sabi
[Related Artifact] Iron Arrowhead

On July 9, 660, the Silla-Tang allied forces landed at Gibeolpo.
130,000 naval troops under Tang general Su Dingfang, 50,000 ground troops under Silla''s General Kim Yu-sin.
180,000 soldiers closed in on Sabi from two directions.

The first battle was fought at Hwangsanbeol.
General Gyebaek of Baekje led a force of 5,000 volunteers.
The Samguk Sagi records: "Before marching to battle, Gyebaek killed his own wife and children with his own hands."
He said death was better than living as a slave.
Five thousand against fifty thousand. They won four times, but fell on the fifth.
Hwangsanbeol was broken.

A long, sharp iron arrowhead — forged to a diamond-tipped point —
was fired on that battlefield.
Even in this small piece of iron, the urgency of the summer of 660 is etched.

On August 2, Su Dingfang''s navy sailed up the Baengmagang River.
A battle broke out on the riverbank before Sabi Fortress, and the Baekje forces were defeated.
On August 13, King Uija fled to Ungjin Fortress.
Those left in Sabi had no choice but to fight, flee, or surrender.

At the western edge of Busosanseong, rising above the Baengmagang River — this cliff.
Nakhwaam.
What happened here is not recorded in any document of the time.
Neither the Samguk Sagi nor the Samguk Yusa describes the events on this cliff.

The name "Nakhwaam" — Rock of Falling Flowers — was given in the Goryeo period or later.
To remember those who threw themselves into the river like falling petals.
Who they were, how many there were — nothing remains.

History recorded the names of kings. The names of generals.
But not the name of whoever fired that iron arrowhead.
Not the name of whoever stood at the edge of this cliff.

The Baengmagang River flowed that day.
It flows still.
The river witnessed everything, but says nothing.', '[大テーマ] 泗沘陥落と百済滅亡
[場所] 落花岩（ナクファアム）
[小テーマ] 660年8月、泗沘陥落直前、この崖で起きた悲劇
[関連遺物] 鉄製鏃（やじり）

660年7月9日、羅唐連合軍が伎伐浦に上陸しました。
唐の将軍・蘇定方率いる水軍13万、新羅の金庾信率いる陸軍5万。
合わせて18万の軍が、二方向から泗沘へと迫りました。

最初の戦いは黄山伐で起きました。
百済の将軍・階伯は決死隊5千を率いて出陣しました。
『三国史記』はこう記しています。「階伯は出陣前、自ら妻子を殺した。」
生きて奴隷になるより、死ぬ方がましだと言いました。
5千対5万。四度の戦いで勝利したものの、五度目で崩れました。
黄山伐の防衛線が突破されました。

長く鋭い鉄製の鏃——先端をひし形に鍛えたその矢は、
この戦場で放たれたものです。
この小さな鉄の欠片ひとつにも、660年の夏の緊迫感が刻まれています。

8月2日、蘇定方の水軍が白馬江を遡上しました。
泗沘城前の川岸で戦闘が起き、百済軍は敗退しました。
8月13日、義慈王は熊津城へ逃げました。
泗沘に残された人々は、戦うか、逃げるか、降伏するかを迫られました。

扶蘇山城の西端、白馬江の上に突き出たこの崖——
落花岩。
ここで何が起きたのか、当時の記録は何も伝えていません。
『三国史記』も『三国遺事』も、この崖での出来事を記録しませんでした。

「落花岩」という名は、高麗時代以降につけられたものです。
花びらが散るように川へ身を投げた人々を偲んで。
その人々が誰であったか、何人いたか、何も残っていません。

歴史は王の名を記録しました。将軍の名を記録しました。
しかし鉄の鏃を放った者の名も、この崖の端に立った者の名も、
記録しませんでした。

白馬江はその日も流れていました。
今も流れ続けています。
川はすべてを見ていましたが、何も語りません。', '[主题] 泗沘陷落与百济灭亡
[地点] 落花岩
[副题] 公元660年8月，泗沘陷落前夕，这座悬崖上发生的悲剧
[相关文物] 铁箭镞

公元660年7月9日，罗唐联军在伎伐浦登陆。
唐将苏定方率水军十三万，新罗大将军金庾信率陆军五万，
合计十八万大军，从两个方向向泗沘逼近。

首先，黄山伐爆发了战斗。
百济将军阶伯率五千敢死队出战。
《三国史记》记载："阶伯出战前，亲手杀死了妻儿。"
他说，与其活着为奴，不如以死殉国。
五千对五万。连胜四阵，却在第五阵溃败。
黄山伐的防线被突破了。

长而锋利的铁箭镞，尖端锻造成菱形——
就是这样的箭，在那片战场上被射出。
这一小块铁片之中，铭刻着660年夏天的紧迫与绝望。

8月2日，苏定方的水军溯白马江而上。
在泗沘城前的江岸展开战斗，百济军队败退。
8月13日，义慈王逃往熊津城。
留在泗沘的人，只能选择战斗、逃亡，或者投降。

扶苏山城西端，耸立于白马江之上的这座悬崖——
落花岩。
这里究竟发生了什么，当时的文献没有留下任何记载。
《三国史记》和《三国遗事》都未曾记录此处的事件。

"落花岩"这个名字，是高丽时代以后才被赋予的。
为了纪念那些如落花般投江的人们。
那些人是谁、有多少人——什么都没有留下。

历史记录了王的名字，记录了将军的名字。
却没有记录那个射出铁箭的人的名字，
也没有记录那个站在悬崖边缘的人的名字。

那一天，白马江依然流淌。
今天，它依然流淌。
江水见证了一切，却什么都没有说。'),
(26, 3, 'SPECIAL', 8, 9, '사비 함락과 백제 멸망', NULL, NULL, NULL, '[대주제] 사비 함락과 백제 멸망
[장소] 정림사지 5층석탑
[소주제] 660년 8월, 소정방이 이 탑에 평제비문을 새기다
[연계 유물] 정림사지 평제비문 탁본, 정림사지 연화문 기와

정림사지 5층석탑.
부여 시내 한복판에 서 있는 이 탑은
백제가 사비로 천도한 538년 무렵에 세워진 것으로 추정됩니다.
높이 8.33미터, 화강암으로 만든 이 탑은
목탑의 섬세한 비례를 돌로 옮긴 백제 석탑의 걸작입니다.
지붕돌이 얇고 넓으며 처마 끝이 살짝 들려 있습니다.
이 탑의 양식은 이후 신라와 고려 석탑의 원형이 되었습니다.

정림사 지붕을 덮었던 연화문 기와에는
동그란 원 안에 활짝 핀 연꽃이 새겨져 있습니다.
연꽃은 불교에서 진흙 속에서도 피어나는 청정함을 뜻합니다.
122년 동안 이 기와들이 햇빛을 받아 빛났을 것입니다.

660년 8월, 이 탑에 글자가 새겨졌습니다.

당나라 장수 소정방이 1층 몸돌 네 면에 한자를 새겼습니다.
"대당평백제국비명(大唐平百濟國碑銘)."
"대당이 백제국을 평정한 비문."

평제비문 탁본에 남아 있는 그 글자들.
"현경 5년 8월, 황제의 명을 받아 백제를 정벌하였다."
백제의 죄목을 나열하고, 당나라의 승리를 기록했습니다.

백제의 탑이 하루아침에 당나라의 승전비가 된 날이었습니다.
연화문 기와가 깔린 정림사 마당을 당나라 병사들이 밟고 지나갔습니다.
승려들은 이미 도망친 뒤였습니다.

소정방은 떠났습니다.
당나라도 결국 이 땅에서 물러났습니다.
하지만 탑에 새겨진 글자는 지금도 남아 있습니다.
탑은 1,400년째 이 자리에 서 있습니다. 국보 9호입니다.', '[Main Theme] The Fall of Sabi and the Collapse of Baekje
[Location] Five-Story Stone Pagoda at Jeongnimsaji
[Sub-theme] August 660 — Su Dingfang carves the Pyeongjae Inscription into this pagoda
[Related Artifact] Rubbing of the Pyeongjae Inscription, Lotus Roof Tile from Jeongnimsaji

The Five-Story Stone Pagoda at Jeongnimsaji.
Standing in the heart of present-day Buyeo,
this pagoda is believed to have been built around 538,
when Baekje moved its capital to Sabi.
8.33 meters tall, carved from granite —
it is a masterpiece of Baekje stone architecture,
translating the proportions of a wooden pagoda into stone.
Its broad, thin roof stones with gently upturned eaves
became the model for later Silla and Goryeo pagodas.

The lotus roof tiles that once covered Jeongnim Temple
are carved with a lotus blossom inside a circular frame.
In Buddhism, the lotus symbolizes purity rising from the mud.
For 122 years, these tiles shone in the sunlight.

In August 660, characters were carved into this pagoda.

Tang general Su Dingfang incised Chinese characters on all four faces of the first-story body stone.
"Daedang Pyeongbaekje Gungbimyeong" —
"Inscription of the Great Tang''s Pacification of the Kingdom of Baekje."

The words preserved in the rubbing of the Pyeongjae Inscription:
"In the eighth month of the fifth year of Xiánqìng, by the Emperor''s command, Baekje was subjugated."
It lists Baekje''s offenses and records Tang''s victory.

This was the day a Baekje pagoda became a Tang victory monument.
Tang soldiers walked across the courtyard of Jeongnim Temple, past those lotus tiles.
The monks had already fled.

Su Dingfang left.
Tang, too, eventually withdrew from this land.
But the words carved into the pagoda remain to this day.
The pagoda has stood in this spot for 1,400 years. National Treasure No. 9.', '[大テーマ] 泗沘陥落と百済滅亡
[場所] 定林寺址五層石塔
[小テーマ] 660年8月、蘇定方がこの塔に平済碑文を刻む
[関連遺物] 平済碑文拓本、定林寺址蓮花文軒丸瓦

定林寺址五層石塔。
現在の扶余市の中心部に建つこの塔は、
百済が泗沘に遷都した538年頃に建てられたと推定されます。
高さ8.33メートル、花崗岩で造られたこの塔は、
木塔の繊細な比例を石で表した百済石塔の傑作です。
屋根石は薄く広く、軒端がわずかに反り上がっています。
この様式はその後の新羅・高麗の石塔の原型となりました。

定林寺の屋根を覆っていた蓮花文軒丸瓦には、
円の中に満開の蓮の花が刻まれています。
仏教において蓮は、泥の中から清らかに咲く象徴です。
122年間、これらの瓦が陽光を受けて輝いていたことでしょう。

660年8月、この塔に文字が刻まれました。

唐の将軍・蘇定方が一層の塔身四面に漢字を刻みました。
「大唐平百済国碑銘」——
「大唐が百済国を平定した碑銘」。

平済碑文拓本に残るその文字たち。
「顕慶五年八月、皇帝の命を受け、百済を征討した。」
百済の罪状を列挙し、唐の勝利を記録しました。

百済の塔が一夜にして唐の戦勝記念碑になった日でした。
蓮花文瓦の敷かれた定林寺の庭を、唐の兵士たちが踏んで通りました。
僧侶たちはすでに逃げ去った後でした。

蘇定方は去りました。
唐もやがてこの地を去りました。
しかし塔に刻まれた文字は今も残っています。
塔は1,400年間、この場所に立ち続けています。国宝第9号です。', '[主题] 泗沘陷落与百济灭亡
[地点] 定林寺址五层石塔
[副题] 公元660年8月，苏定方在此塔上刻下平济碑文
[相关文物] 平济碑文拓本，定林寺址莲花纹瓦当

定林寺址五层石塔。
矗立于今日扶余市中心的这座石塔，
推测建于538年百济迁都泗沘前后。
塔高8.33米，由花岗岩雕凿而成，
是将木塔精致的比例转译为石造的百济石塔杰作。
塔顶石薄而宽，檐角微微翘起，
这一形制成为此后新罗与高丽石塔的原型。

曾覆盖定林寺屋顶的莲花纹瓦当，
圆形轮廓内雕刻着盛开的莲花。
在佛教中，莲花象征着从淤泥中绽放的清净之心。
一百二十二年间，这些瓦当在阳光下熠熠生辉。

660年8月，这座塔上被刻下了文字。

唐将苏定方在一层塔身四面刻下汉字。
"大唐平百济国碑铭"——
"大唐平定百济国之碑铭。"

平济碑文拓本上留存的那些字迹：
"显庆五年八月，奉皇帝之命，征讨百济。"
列举百济之罪，记录唐朝之胜。

就在这一天，百济的塔成了唐朝的战胜纪念碑。
唐朝士兵踏过铺有莲花纹瓦当的定林寺庭院。
僧侣们早已逃离。

苏定方离开了。
唐朝最终也撤出了这片土地。
但刻入塔中的文字，至今犹存。
这座塔，已在此矗立一千四百年。国宝第9号。'),
(27, 12, 'SPECIAL', 8, 9, '사비 함락과 백제 멸망', NULL, NULL, NULL, '[대주제] 사비 함락과 백제 멸망
[장소] 고란사
[소주제] 660년 8월, 승려들이 금동대향로를 물통 속에 숨기고 도망치다
[연계 유물] 장란형토기

부소산성 북쪽 절벽 아래, 백마강에 면한 자리에 고란사가 있습니다.
이 절 가까이 능산리에는 왕실 추모 사찰이 있었습니다.
567년, 위덕왕이 아버지 성왕의 명복을 빌기 위해 세운 능산리 사지.
이 절에서 1993년, 금동대향로가 출토되었습니다.

높이 61.8센티미터, 금동으로 만든 이 향로의 뚜껑에는 봉황이 앉아 있고,
74개의 산봉우리와 12개의 인물상, 5명의 악사가 악기를 연주하는 모습이 새겨져 있습니다.
백제 최고의 공예품. 지금은 국보 287호입니다.

이 향로가 어떻게 땅속에 묻히게 되었는지, 기록은 없습니다.
다만 발굴 당시 향로는 나무 상자 안에 들어 있었고,
그 상자는 급하게 파놓은 구덩이 속에 있었습니다.
660년 사비 함락 직전, 누군가가 서둘러 숨긴 것으로 추정됩니다.

장란형토기. 긴 달걀 모양의 이 대형 항아리는
백제에서 물과 곡식을 저장하던 그릇입니다.
사비 도성 곳곳에서 출토되는 가장 흔한 저장 용기였습니다.
승려들은 아마도 이런 항아리나 통 속에 향로를 숨겼을 것입니다.
귀중한 것을 가장 평범한 것 속에 감추는 방법.

며칠만 숨기면 된다고 생각했을 것입니다.
당나라 군사들이 물 항아리 속까지 들여다볼 리 없다고 생각했을 것입니다.

하지만 백제는 그 길로 멸망했습니다.
승려들이 다시 돌아왔는지 알 수 없습니다.
향로는 1,300년 넘게 그 자리에서 기다렸습니다.

1993년 12월 12일, 땅속에서 올라온 향로는
지금 국립부여박물관에 있습니다.
항아리는 썩었지만, 향로는 살아남았습니다.', '[Main Theme] The Fall of Sabi and the Collapse of Baekje
[Location] Goransa Temple
[Sub-theme] August 660 — Monks hide the Gilt-bronze Incense Burner in a water vessel and flee
[Related Artifact] Jangran-hyeong Pottery Jar

At the foot of the northern cliff of Busosanseong, facing the Baengmagang River, stands Goransa Temple.
Nearby, at Neungsan-ri, there was a royal memorial temple.
Built in 567 by King Wideok to pray for the soul of his father, King Seong —
this was the Neungsan-ri Temple Site.
In 1993, the Gilt-bronze Incense Burner was unearthed here.

Standing 61.8 centimeters tall, its lid is crowned by a phoenix in flight.
74 mountain peaks, 12 human figures, and 5 musicians playing instruments are carved into its surface.
The finest surviving work of Baekje craftsmanship. Now National Treasure No. 287.

How the incense burner came to be buried — no record survives.
But at the time of excavation, it was found inside a wooden box,
and that box was inside a hastily dug pit.
Archaeologists believe someone hid it in a hurry, just before the fall of Sabi in 660.

The jangran-hyeong jar — a large, elongated oval storage vessel —
was used throughout Baekje to store water and grain.
The most common storage container found across Sabi.
The monks likely hid the incense burner inside a jar or vessel like this one.
The method of concealing something precious inside the most ordinary of objects.

They must have thought a few days would be enough.
That Tang soldiers would never look inside a water jar.

But Baekje collapsed, and never recovered.
Whether the monks came back — no one knows.
The incense burner waited in that spot for over 1,300 years.

On December 12, 1993, it emerged from the earth.
It now rests in the Buyeo National Museum.
The jar rotted away. The incense burner survived.', '[大テーマ] 泗沘陥落と百済滅亡
[場所] 皐蘭寺（コランサ）
[小テーマ] 660年8月、僧侶たちが金銅大香炉を水桶の中に隠して逃げ去る
[関連遺物] 長卵形土器

扶蘇山城の北側の崖の下、白馬江に面した場所に皐蘭寺があります。
この寺の近く、陵山里には王室の追悼寺院がありました。
567年、威徳王が父・聖王の冥福を祈るために建てた陵山里寺址です。
この寺から1993年、金銅大香炉が出土しました。

高さ61.8センチメートル、金銅製のこの香炉の蓋には鳳凰が座り、
74の山峰と12の人物像、5人の楽師が楽器を演奏する場面が刻まれています。
百済最高の工芸品。今は国宝第287号です。

この香炉がどのように地中に埋まったのか、記録は残っていません。
ただ、発掘当時、香炉は木箱の中に入っており、
その木箱は急いで掘られた穴の中にありました。
660年の泗沘陥落直前、誰かが急いで隠したと推測されています。

長卵形土器——細長い卵型のこの大型の甕は、
百済で水や穀物を貯蔵するために使われた器です。
泗沘都城の各所から最も多く出土する貯蔵容器でした。
僧侶たちはおそらく、このような甕や桶の中に香炉を隠したでしょう。
貴重なものを最もありふれたものの中に隠す方法です。

数日隠せば十分だと思っていたでしょう。
唐の兵士が水甕の中まで調べるはずがないと思っていたでしょう。

しかし百済はそのまま滅亡しました。
僧侶たちが戻ってきたかどうか、わかりません。
香炉は1,300年以上、その場所で待ち続けました。

1993年12月12日、地中から現れた香炉は、
今、扶余国立博物館にあります。
甕は腐り果てましたが、香炉は生き残りました。', '[主题] 泗沘陷落与百济灭亡
[地点] 皋兰寺
[副题] 公元660年8月，僧侣们将金铜大香炉藏入水桶后仓皇出逃
[相关文物] 长卵形土器

扶苏山城北侧悬崖之下，面朝白马江，这里矗立着皋兰寺。
寺庙附近的陵山里，曾有一座王室祭祀寺院——
567年，威德王为祈愿父亲圣王冥福而建的陵山里寺址。
1993年，金铜大香炉在此出土。

炉高61.8厘米，金铜铸造，炉盖之上伫立着一只凤凰，
74座山峰、12位人物造像，以及5名乐师演奏的场景，
精刻于炉身之上。
百济最高工艺之作。今为第287号国宝。

香炉如何被埋入地下，史无记载。
发掘时，香炉置于木箱之中，
木箱藏于一处匆忙挖就的坑穴里。
考古学者推断，这是660年泗沘陷落前夕，
有人仓皇藏匿所为。

长卵形土器——这种细长椭圆形的大型陶罐，
是百济用于储存水和粮食的器皿，
是泗沘都城各处出土最多的储存容器。
僧侣们大概正是将香炉藏入这样的坛罐之中。
将珍贵之物，藏于最平凡之物的内里——
这是乱世中的生存智慧。

他们一定以为，躲几天就够了。
唐军怎会翻查水罐的内部。

然而百济就此灭亡，再未复国。
僧侣们是否回来过，无从得知。
香炉在那里等待了一千三百余年。

1993年12月12日，香炉从土中重见天日。
如今陈列于扶余国立博物馆。
坛罐腐烂了，香炉却留了下来。'),
(28, 13, 'SPECIAL', 8, 9, '사비 함락과 백제 멸망', NULL, NULL, NULL, '[대주제] 사비 함락과 백제 멸망
[장소] 구드래나루터·백마강
[소주제] 660년 8월, 의자왕과 백성 1만 2천이 이 나루에서 당나라 배에 실리다
[연계 유물] 스에키계토기편

구드래.
백제어로 "큰 나루"를 뜻한다는 설이 있습니다.
사비도성의 서쪽, 백마강에 면한 이 나루는
백제 122년 동안 중국, 왜(일본), 신라와 오가는
사람과 물자의 관문이었습니다.

스에키는 일본에서 만들어진 경질 회색 토기입니다.
단단하게 구워진 표면, 촘촘한 격자 문양.
이 토기 조각이 부여 쌍북리, 사비도성 안에서 출토되었습니다.
일본에서 만들어진 그릇이 백제 왕도 안에 있었다는 것은
이 나루가 얼마나 활발한 교역로였는지를 보여줍니다.

백제와 왜는 오랜 우방이었습니다.
불상과 불경, 박사와 기술자들이 이 강을 타고 왜로 건너갔고,
왜에서는 스에키 토기와 같은 물자들이 역으로 들어왔습니다.
양국의 물자와 사람이 이 나루에서 오고 갔습니다.

그러나 660년 8월, 이 나루에서 전혀 다른 배가 떠났습니다.

《삼국사기》는 기록합니다.
"의자왕과 태자 효, 왕자들과 신료 93명, 백성 1만 2천 807명이
당나라로 끌려갔다."

교역선이 오가던 나루에서 포로선이 떠났습니다.
다시는 돌아오지 못할 길이었습니다.

3년 뒤인 663년 9월, 백강 전투가 끝났습니다.
살아남은 백제 유민들과 왜의 군사들이 이 강을 건너 일본으로 향했습니다.
《일본서기》는 기록합니다. "백제의 나라가 이미 끊어졌다."

나루터는 지금도 여기 있습니다.
강물도 흐릅니다.
스에키 토기 조각 하나가 그 교류의 기억을 간직하고 있습니다.', '[Main Theme] The Fall of Sabi and the Collapse of Baekje
[Location] Gudeurae Ferry · Baengmagang River
[Sub-theme] August 660 — King Uija and 12,000 people are loaded onto Tang ships at this ferry
[Related Artifact] Sue Ware Pottery Fragment

Gudeurae.
Some say the name comes from an old Baekje word meaning "great ferry."
On the western edge of Sabi, facing the Baengmagang River,
this landing served for 122 years as the gateway for people and goods
moving between China, Wa (Japan), and Silla.

Sue ware is a hard, gray-blue pottery made in Japan.
Its dense, textured surface — fired at high heat.
A fragment of this pottery was excavated at Ssangbuk-ri, inside the walls of Sabi.
Japanese-made vessels found within the Baekje royal capital —
evidence of how active this ferry truly was as a trade route.

Baekje and Wa were longtime allies.
Buddhist statues, scriptures, scholars, and craftsmen crossed this river to Wa.
In return, goods like Sue ware came back the other way.
People and goods of both nations passed through this ferry.

But in August 660, a very different kind of ship departed from this landing.

The Samguk Sagi records:
"King Uija, Crown Prince Hyo, the princes, 93 officials, and 12,807 subjects
were taken to Tang."

Where trade ships once came and went, a ship of captives set sail.
A journey with no return.

Three years later, in September 663, the Battle of Baekgang ended.
Surviving Baekje refugees and Japanese soldiers crossed this river toward Japan.
The Nihon Shoki records: "The kingdom of Baekje is no more."

The ferry landing is still here.
The river still flows.
A single fragment of Sue ware holds the memory of that exchange.', '[大テーマ] 泗沘陥落と百済滅亡
[場所] 구드래渡し場・白馬江
[小テーマ] 660年8月、義慈王と民1万2千人がこの渡し場で唐の船に乗せられる
[関連遺物] 須恵器系土器片

구드래。
百済語で「大きな渡し場」を意味するという説があります。
泗沘都城の西、白馬江に面したこの渡し場は、
百済の122年間、中国・倭（日本）・新羅との
人と物の往来の玄関口でした。

須恵器は日本で作られた硬質の灰色陶器です。
高温で焼き締められた表面、細かな格子文様。
この土器の破片が、扶余の双北里——泗沘都城の内部で出土しました。
日本製の器が百済の王都の中にあったということは、
この渡し場がいかに活発な交易路であったかを示しています。

百済と倭は長年の友好国でした。
仏像や経典、博士や職人たちがこの川を渡って倭へ向かい、
倭からは須恵器のような品々が逆に入ってきました。
両国の人と物が、この渡し場で行き交いました。

しかし660年8月、この渡し場から全く異なる船が出発しました。

『三国史記』はこう記しています。
「義慈王、太子孝、王子たちと臣僚93名、民12,807人が
唐へ連れ去られた。」

交易船が往来した渡し場から、囚人船が出発しました。
二度と帰れない道でした。

3年後の663年9月、白江の戦いが終わりました。
生き残った百済遺民と倭の兵士たちが、この川を渡って日本へ向かいました。
『日本書紀』はこう記しています。「百済の国、すでに絶えたり。」

渡し場は今もここにあります。
川の水も流れています。
須恵器の破片ひとつが、その交流の記憶を守り続けています。', '[主题] 泗沘陷落与百济灭亡
[地点] 구드래渡口·白马江
[副题] 公元660年8月，义慈王与一万两千百姓在此渡口被装上唐朝船只
[相关文物] 须惠器系陶器片

구드래。
有说法认为这个名字来自百济语，意为"大渡口"。
位于泗沘都城西侧、白马江畔的这处渡口，
在百济一百二十二年间，是连通中国、倭国（日本）、新罗的
人员与物资往来的门户。

须惠器是日本制造的硬质灰色陶器。
烧制坚硬的表面，细密的格纹。
这片陶器碎片出土于扶余双北里，即泗沘都城之内。
日本制造的器皿出现在百济王都之中，
证明了这处渡口作为贸易通道何等繁忙。

百济与倭国是长久以来的盟友。
佛像、佛经、博士与工匠沿这条江渡往倭国，
倭国则以须惠器等物资作为回馈。
两国的人与物，在这处渡口往来交流。

然而660年8月，这处渡口驶出了一艘截然不同的船。

《三国史记》记载：
"义慈王、太子孝、诸王子与臣僚九十三人、百姓一万两千八百零七人，
被押往唐朝。"

商船往来的渡口，驶出了囚船。
一条有去无回的路。

三年后，663年9月，白江之战结束。
幸存的百济遗民与倭国将士渡过这条江，前往日本。
《日本书纪》记载："百济之国，已然断绝。"

渡口至今仍在这里。
江水依然流淌。
一片须惠器碎片，珍藏着那段交流的记忆。'),
(29, 2, 'SPECIAL', 10, 12, '부흥운동과 유민의 시대', NULL, NULL, NULL, '[대주제] 부흥운동과 유민의 시대
[장소] 낙화암·백마강
[소주제] 660년 이후, 텅 빈 사비. 이름 없이 간 사람들을 기억하는 계절

660년 8월 이후, 사비는 비어갔습니다.

당나라는 사비에 웅진도독부를 설치했습니다.
《삼국사기》에 따르면 의자왕의 아들 부여융이 웅진도독으로 임명되어
당나라의 통치를 보좌했습니다.
하지만 도성을 채웠던 사람들은 이미 사라진 뒤였습니다.

일부는 당나라로 끌려갔습니다.
의자왕과 1만 2천 807명.
의자왕은 그해 낙양에서 숨졌습니다. 그 땅에 묻혔습니다.
고향으로 돌아오지 못했습니다.

일부는 왜로 건너갔습니다.
《일본서기》는 663년 이후 대규모 백제 유민이 일본으로 건너왔다고 기록합니다.
귀족과 기술자들이 포함되어 있었고,
이들은 일본 아스카 문화 형성에 기여했습니다.
백제가 사라진 뒤, 백제의 문화는 일본에서 살아남았습니다.

일부는 신라에 흡수되었습니다.
신라는 백제 유민 중 일부에게 관직을 주고 받아들였습니다.
그들은 신라 사람이 되었습니다.
스스로 원했는지, 그렇지 않았는지는 알 수 없습니다.

그리고 이름도 직위도 없던 사람들은
기록에도 남지 않은 채 흩어졌습니다.

《삼국사기》가 기록한 1만 2천 807명.
하지만 사비의 인구는 그보다 훨씬 많았을 것입니다.
기록에 없는 사람들이 훨씬 더 많았습니다.
그들이 어디로 갔는지, 어떻게 살았는지, 우리는 알 수 없습니다.

낙화암.
이 절벽은 660년 8월에도 여기 있었고,
663년 가을에도 여기 있었습니다.
도성이 비어갈 때도, 부흥운동이 꺼질 때도
절벽은 바뀌지 않았습니다.

낙화암 아래 백마강은 흘렀습니다.
660년에도, 663년에도, 그 이후에도.
강은 바뀌지 않았습니다.
강변의 사람들이 바뀌었을 뿐입니다.

강은 지금도 흐릅니다.
이름 없이 간 사람들 대신.', '[Main Theme] The Revival Movement and the Age of Refugees
[Location] Nakhwaam · Baengmagang River
[Sub-theme] After 660 — Sabi stands empty. The river flows on. A season that remembers those who left without a name.

After August 660, Sabi emptied.

Tang established the Ungjin Protectorate in Sabi.
According to the Samguk Sagi, Buyeo Yung — King Uija''s son —
was appointed Protector-General of Ungjin to assist Tang''s administration.
But the people who had filled this capital were already gone.

Some were taken to Tang.
King Uija and 12,807 subjects.
King Uija died that same year in Luoyang. He was buried there.
He never returned home.

Some crossed to Wa.
The Nihon Shoki records a large influx of Baekje refugees into Japan after 663.
They included nobles and skilled craftspeople,
and they contributed to the formation of Japan''s Asuka culture.
After Baekje disappeared, Baekje''s culture lived on in Japan.

Some were absorbed into Silla.
Silla accepted certain Baekje refugees and gave them official positions.
They became people of Silla.
Whether they chose this willingly — no one can say.

And those without title, without name —
they scattered, leaving no trace in any record.

The 12,807 counted by the Samguk Sagi.
But Sabi''s population must have been far greater.
Far more people left without being recorded.
Where they went, how they lived — we cannot know.

Nakhwaam.
This cliff was here in August 660.
It was here in the autumn of 663.
As the capital emptied. As the revival movement faded.
The cliff did not change.

The Baengmagang River flowed beneath Nakhwaam.
In 660. In 663. And after.
The river did not change.
Only the people along its banks changed.

The river flows still.
In place of those who left without a name.', '[大テーマ] 復興運動と遺民の時代
[場所] 落花岩・白馬江
[小テーマ] 660年以降、空となった泗沘。白馬江だけが流れる。名もなく去った人々を記憶する季節。

660年8月以降、泗沘は空になっていきました。

唐は泗沘に熊津都督府を設置しました。
『三国史記』によれば、義慈王の息子・扶余隆が熊津都督に任命され、
唐の統治を補佐しました。
しかし都城を満たしていた人々は、すでに消えていました。

一部は唐へ連れ去られました。
義慈王と12,807人の民。
義慈王はその年、洛陽で息を引き取りました。その地に葬られました。
故郷に帰ることはありませんでした。

一部は倭へ渡りました。
『日本書紀』は、663年以降、多くの百済遺民が日本へ渡ったと記録しています。
貴族や職人が含まれており、
彼らは日本の飛鳥文化の形成に貢献しました。
百済が消えた後、百済の文化は日本で生き続けました。

一部は新羅に吸収されました。
新羅は百済の遺民の一部を受け入れ、官職を与えました。
彼らは新羅の人になりました。
それを望んだのかどうかは、わかりません。

そして名もなく、官位もない人々は、
記録に残ることなく散っていきました。

『三国史記』が記録した12,807人。
しかし泗沘の人口は、それをはるかに上回っていたはずです。
記録されなかった人々がはるかに多くいました。
彼らがどこへ行き、どのように生きたのか、私たちには知る術がありません。

落花岩。
この崖は660年8月にもここにあり、
663年の秋にもここにありました。
都城が空になっていくときも、復興運動が消えていくときも、
この崖は変わりませんでした。

落花岩の下を、白馬江が流れていました。
660年も、663年も、その後も。
川は変わりませんでした。
川のほとりの人々だけが、変わりました。

川は今も流れています。
名もなく去った人々の代わりに。', '[主题] 复兴运动与遗民时代
[地点] 落花岩·白马江
[副题] 660年后，泗沘空城。江水流淌。铭记那些无名而去的人们的季节。

660年8月后，泗沘渐渐空了。

唐朝在泗沘设立了熊津都督府。
据《三国史记》，义慈王之子扶余隆被任命为熊津都督，
协助唐朝推行统治。
但曾经填满这座都城的人们，早已离去。

一部分人被押往唐朝。
义慈王与一万两千八百零七名百姓。
义慈王当年在洛阳去世，葬于异乡，
再未能回到故土。

一部分人渡海前往倭国。
《日本书纪》记载，663年后，大批百济遗民渡海来到日本。
其中包括贵族与工匠，
他们参与了日本飞鸟文化的形成。
百济消失后，百济的文化在日本延续了下来。

一部分人被新罗吸收。
新罗接纳了部分百济遗民，授予其官职。
他们成了新罗人。
是否出于自愿，无从得知。

而那些没有名字、没有官位的人们，
就这样散去，未留下任何记载。

《三国史记》所记的一万两千八百零七人。
但泗沘的人口，远不止于此。
没有被记录的人，要多得多。
他们去了哪里，如何度日，我们无从得知。

落花岩。
这座悬崖，在660年8月时在这里，
在663年秋时也在这里。
都城空去时，复兴运动熄灭时，
这座悬崖，没有改变。

落花岩之下，白马江流淌。
660年如此，663年如此，此后亦然。
江水没有改变。
只有江畔的人们，换了又换。

江水至今仍在流淌。
替那些无名而去的人们，流淌。'),
(30, 3, 'SPECIAL', 10, 12, '부흥운동과 유민의 시대', NULL, NULL, NULL, '[대주제] 부흥운동과 유민의 시대
[장소] 정림사지 5층석탑
[소주제] 663년 이후, 소정방의 글이 새겨진 채 탑만 홀로 남다
[연계 유물] 정림사지 연화문 기와, 정림사지 평제비문 탁본

660년 8월, 소정방이 탑에 비문을 새기고 떠났습니다.
사람들도 사라졌습니다.
정림사 마당에 연화문 기와가 흩어졌습니다.

정림사 지붕을 덮었던 연화문 기와.
연꽃 문양 한가운데 작은 씨방이 박혀 있고,
꽃잎 여덟 장이 가지런히 펼쳐져 있습니다.
불교에서 연꽃은 진흙 속에서도 피어나는 청정함을 뜻합니다.
망국의 진흙 속에서도 이 기와는 아름다웠습니다.

663년, 부흥운동이 무너졌습니다.
유민들은 흩어졌습니다.
하지만 탑은 무너지지 않았습니다.

평제비문 탁본에 새겨진 소정방의 글씨.
백제의 탑에 당나라의 승전을 새긴 그 글씨는
탑을 치욕스럽게 만들려 했을 것입니다.
하지만 오히려 그 글씨 덕분에
660년 8월이 어떤 날이었는지, 1,400년이 지난 지금도 알 수 있습니다.
치욕을 새긴 돌이 오히려 역사를 증언하는 증거가 되었습니다.

소정방은 이겼습니다. 하지만 그의 나라는 이 땅을 떠났습니다.
백제는 졌습니다. 하지만 백제가 쌓은 탑은 남았습니다.

정림사지 발굴 조사 결과, 백제 이후 고려시대에 이 절이 다시 중창된 흔적이 확인됩니다.
누군가가 이 자리로 돌아왔다는 뜻입니다.
폐허가 된 마당을 다시 쓸고, 기와를 다시 올렸습니다.
탑이 서 있는 한 이 자리를 기억할 수 있었습니다.

탑은 백제의 자랑이었다가, 당나라의 전리품이 되었다가,
유민들에게는 기억의 닻이 되었습니다.

지금 이 탑은 국보 9호입니다.
1,400년 동안 서 있었습니다.
연화문 기와의 연꽃처럼, 무너지지 않았습니다.', '[Main Theme] The Revival Movement and the Age of Refugees
[Location] Five-Story Stone Pagoda at Jeongnimsaji
[Sub-theme] After 663 — The pagoda stands alone with Su Dingfang''s inscription. Refugees gaze at it from afar, remembering Baekje.
[Related Artifact] Lotus Roof Tile from Jeongnimsaji, Rubbing of the Pyeongjae Inscription

In August 660, Su Dingfang carved his inscription into the pagoda and left.
The people disappeared too.
Lotus roof tiles scattered across the courtyard of Jeongnim Temple.

The lotus tiles that once covered Jeongnim Temple''s roof —
a lotus blossom at the center, eight petals spread evenly around it.
In Buddhism, the lotus means purity rising from the mud.
Even in the mud of a fallen kingdom, these tiles were beautiful.

In 663, the revival movement collapsed.
Refugees scattered.
But the pagoda did not fall.

The inscription Su Dingfang carved into the rubbing —
that writing on a Baekje pagoda, proclaiming Tang''s victory —
must have been intended to humiliate.
But because of that inscription, we can still know today
what August 660 was like, 1,400 years later.
The stone of humiliation became a witness to history.

Su Dingfang won. But his nation left this land.
Baekje lost. But the pagoda Baekje built remained.

Archaeological excavations at Jeongnimsaji confirmed signs of reconstruction during the Goryeo period.
Someone came back to this place.
They swept the ruined courtyard. They raised new roof tiles.
As long as the pagoda stood, this place could be remembered.

The pagoda was Baekje''s pride. Then Tang''s trophy. Then a refugee''s anchor of memory.

This pagoda is now National Treasure No. 9.
It has stood for 1,400 years.
Like the lotus on the roof tile — it has not fallen.', '[大テーマ] 復興運動と遺民の時代
[場所] 定林寺址五層石塔
[小テーマ] 663年以降、蘇定方の文字を刻んだまま塔だけが残る。遺民たちは遠くからこの塔を見つめ、百済を偲ぶ。
[関連遺物] 定林寺址蓮花文軒丸瓦、平済碑文拓本

660年8月、蘇定方が塔に碑文を刻んで去りました。
人々も消えました。
定林寺の庭に、蓮花文軒丸瓦が散乱しました。

定林寺の屋根を覆っていた蓮花文軒丸瓦——
蓮の花の中央に小さな蓮房があり、
八枚の花びらが整然と広がっています。
仏教において蓮は、泥の中でも咲く清らかさを象徴します。
亡国の泥の中でも、この瓦は美しかったのです。

663年、復興運動が崩壊しました。
遺民たちは散り散りになりました。
しかし塔は倒れませんでした。

拓本に刻まれた蘇定方の文字——
百済の塔に唐の勝利を刻んだそれは、
塔を辱めようとしたことでしょう。
しかしその文字があったからこそ、
660年8月がどんな日だったのか、
1,400年後の今日も知ることができます。
恥辱を刻んだ石が、むしろ歴史を証言する証拠となりました。

蘇定方は勝ちました。しかし彼の国はこの地を去りました。
百済は負けました。しかし百済が積んだ塔は残りました。

定林寺址の発掘調査で、百済の後、高麗時代にこの寺が再建された痕跡が確認されています。
誰かがこの場所へ戻ってきたということです。
廃墟となった庭を掃き、瓦を再び葺きました。
塔が立っている限り、この場所を記憶できました。

塔は百済の誇りであり、唐の戦利品となり、
遺民たちにとっては記憶の錨となりました。

今、この塔は国宝第9号です。
1,400年間、立ち続けてきました。
蓮花文瓦の蓮の花のように——倒れることなく。', '[主题] 复兴运动与遗民时代
[地点] 定林寺址五层石塔
[副题] 663年后，塔身刻着苏定方的文字，独自矗立。遗民们从远处凝望这座塔，铭记百济。
[相关文物] 定林寺址莲花纹瓦当，平济碑文拓本

660年8月，苏定方在塔上刻下碑文后离去。
人们也消失了。
定林寺庭院中，莲花纹瓦当四散破碎。

曾覆盖定林寺屋顶的莲花纹瓦当——
莲花纹中央有细小的莲蓬，
八片花瓣整齐舒展。
在佛教中，莲花象征从淤泥中绽放的清净。
即使在亡国的泥泞之中，这片瓦当依然美丽。

663年，复兴运动崩溃。
遗民们四散离去。
然而这座塔，没有倒下。

苏定方刻在拓本上的那些字迹——
将唐朝胜利刻入百济之塔，
本意或许是为了羞辱。
然而正因那些文字，
660年8月是怎样的一天，
一千四百年后的今天，我们仍然得以知晓。
刻录耻辱的石头，反而成了见证历史的证据。

苏定方胜利了。但他的国家离开了这片土地。
百济失败了。但百济建造的塔留了下来。

定林寺址考古发掘证实，百济之后，高丽时代此寺曾再度重建。
有人回到了这里。
扫去废墟上的尘土，重新铺上了瓦。
只要塔还矗立，这片土地就可以被铭记。

这座塔，曾是百济的骄傲，后成唐朝的战利品，
再后来，成了遗民们记忆的锚。

如今，这座塔是第9号国宝。
已矗立一千四百年。
如同瓦当上的莲花——未曾倒下。'),
(31, 4, 'SPECIAL', 10, 12, '부흥운동과 유민의 시대', NULL, NULL, NULL, '[대주제] 부흥운동과 유민의 시대
[장소] 부여왕릉원 (능산리 고분군)
[소주제] 663년 가을, 부흥운동이 끝나다. 왕릉을 지키던 마지막 사람들도 떠나다
[연계 유물] 국보 능산리사지 석조사리감

부여 능산리에는 7기의 무덤이 남아 있습니다.
동쪽과 서쪽 봉우리에 나뉘어 배치된 이 무덤들은
백제 사비 시대 왕과 왕족의 능으로 추정됩니다.
도굴로 대부분의 부장품이 사라졌지만,
일부 무덤에서 금동 장식품과 금송 목관 파편이 출토되었습니다.
금송은 일본산 고급 목재로, 무령왕릉에서도 사용된 재목입니다.

왕릉 바로 옆에는 왕실 원찰이 있었습니다.
능산리 사지. 567년, 위덕왕이 아버지 성왕의 명복을 빌기 위해 세운 절입니다.

능산리 사지 석조사리감은 이 절에서 출토된 국보입니다.
높이 74센티미터의 화강암 덩어리 안에 사리를 모시는 감실이 뚫려 있고,
입구 양쪽에 한자가 새겨져 있습니다.
"백제 창왕 13년 정해년에, 매□공주가 사리를 공양하였다."
창왕은 위덕왕의 다른 이름입니다.
성왕의 죽음을 슬퍼하며 딸이 사리를 바쳤습니다.
왕실의 슬픔이 돌 위에 새겨진 것입니다.

이 사리감이 만들어진 567년부터 사비가 무너진 660년까지,
승려들은 이 절에서 왕릉을 관리했습니다.
매일 아침 향을 피우고, 절기마다 제사를 올렸습니다.

660년, 사비가 함락되자 절은 버려졌습니다.
663년, 부흥운동마저 끝나자 왕릉을 기억하는 사람들이 사라졌습니다.
사리감은 땅속에 묻혔습니다.

무덤은 그대로였습니다.
잔디가 자라고, 바람이 불고, 계절이 바뀌었습니다.
하지만 제사를 올리는 사람이 없어졌습니다.

기억하는 사람이 없어지는 것,
그것이 두 번째 죽음입니다.', '[Main Theme] The Revival Movement and the Age of Refugees
[Location] Buyeo Royal Tombs (Neungsan-ri Ancient Tombs)
[Sub-theme] Autumn 663 — The revival movement ends. The last caretakers of the royal tombs depart.
[Related Artifact] Stone Sarira Casket from Neungsan-ri Temple Site (National Treasure)

In Neungsan-ri, Buyeo, seven tombs remain.
Distributed across eastern and western hillocks,
these are believed to be the royal mausoleums of kings and royal family members of Sabi-period Baekje.
Looting destroyed most of the burial goods,
but some tombs yielded gilt-bronze ornaments and fragments of Japanese cedar coffins.
Japanese cedar was a premium timber — the same wood used in King Muryeong''s tomb.

Directly beside the royal tombs stood a royal memorial temple.
Neungsan-ri Temple Site. Built in 567 by King Wideok to pray for his father, King Seong.

The Stone Sarira Casket from Neungsan-ri Temple Site is a National Treasure unearthed here.
Inside a 74-centimeter block of granite, a niche was carved to enshrine sacred relics.
Chinese characters flank the entrance:
"In the thirteenth year of King Chang of Baekje, Princess Mae□ offered these sarira."
King Chang is another name for King Wideok.
A daughter grieving her grandfather offered sacred relics.
Royal sorrow carved into stone.

From 567, when this casket was made, until 660, when Sabi fell —
monks tended the royal tombs from this temple.
They burned incense each morning. They performed rites at every seasonal observance.

In 660, when Sabi fell, the temple was abandoned.
In 663, when the revival movement ended, those who remembered the tombs disappeared.
The sarira casket was buried in the earth.

The tombs remained as they were.
Grass grew. Wind blew. Seasons changed.
But there was no one left to offer rites.

To be forgotten —
that is the second death.', '[大テーマ] 復興運動と遺民の時代
[場所] 扶余王陵苑（陵山里古墳群）
[小テーマ] 663年秋、復興運動が終わる。王陵を守っていた最後の人々も去る。
[関連遺物] 国宝 陵山里寺址石造舎利龕

扶余の陵山里に、七基の墓が残っています。
東西の丘に分かれて配置されたこれらの墓は、
百済泗沘時代の王と王族の陵墓と推定されています。
盗掘によって副葬品のほとんどが失われましたが、
一部の墓から金銅装飾品と金松の木棺の破片が出土しています。
金松は日本産の高級木材で、武寧王陵でも使用された材です。

王陵のすぐ隣には、王室の願刹がありました。
陵山里寺址。567年、威徳王が父・聖王の冥福を祈るために建てた寺です。

陵山里寺址石造舎利龕は、この寺から出土した国宝です。
高さ74センチメートルの花崗岩の塊の中に舎利を安置する龕室が穿たれ、
入口の両脇に漢字が刻まれています。
「百済昌王十三年丁亥、枚□公主舎利を供養す。」
昌王は威徳王の別名です。
聖王の死を悼み、娘が舎利を捧げました。
王室の悲しみが石の上に刻まれたのです。

この舎利龕が造られた567年から泗沘が陥落した660年まで、
僧侶たちはこの寺で王陵を管理していました。
毎朝香を焚き、季節ごとに祭祀を執り行いました。

660年、泗沘が陥落すると、寺は捨てられました。
663年、復興運動が終わると、王陵を記憶する人々が消えました。
舎利龕は土の中に埋もれました。

墓はそのままでした。
草が生え、風が吹き、季節が変わりました。
しかし祭祀を捧げる人が、いなくなりました。

記憶する人がいなくなること——
それが二度目の死です。', '[主题] 复兴运动与遗民时代
[地点] 扶余王陵苑（陵山里古坟群）
[副题] 663年秋，复兴运动终结，守护王陵的最后一批人也离去了
[相关文物] 国宝 陵山里寺址石造舍利龛

扶余陵山里，留存着七座古墓。
分布于东西两侧山丘的这些墓葬，
推测为百济泗沘时代的王与王族陵寝。
虽因盗掘，大部分陪葬品已荡然无存，
但部分墓葬中出土了金铜饰品与金松木棺残片。
金松是日本产的高级木材，武宁王陵中亦曾使用。

王陵旁边，曾有一座王室愿刹。
陵山里寺址——567年，威德王为祈愿父亲圣王冥福而建。

陵山里寺址石造舍利龛，是在此出土的国宝。
74厘米高的花岗岩石块内凿出龛室，供奉舍利，
龛口两侧刻有汉字：
"百济昌王十三年丁亥，枚□公主供养舍利。"
昌王，即威德王之另称。
女儿悲悼祖父圣王，献上舍利。
王室的哀恸，镌刻于石上。

自567年舍利龛铸造之时起，直至660年泗沘陷落，
僧侣们在此寺院守护王陵，晨起焚香，每逢节令举行祭礼。

660年，泗沘陷落，寺院被废弃。
663年，复兴运动终结，记得王陵的人们消失了。
舍利龛被埋入地下。

古墓依旧原样矗立。
青草生长，风吹过，季节更迭。
但再无人前来献祭。

记得的人消失——
那是第二次死亡。'),
(32, 8, 'SPECIAL', 10, 12, '부흥운동과 유민의 시대', NULL, NULL, NULL, '[대주제] 부흥운동과 유민의 시대
[장소] 무량사
[소주제] 663년 가을 이후, 사비를 떠난 유민들이 이 산속 사찰에 모여들다
[연계 유물] 금동관음보살입상, 무량사 오층석탑 탁본

충청남도 부여군 외산면, 만수산 깊은 곳에 무량사가 있습니다.
사비에서 동쪽으로 수십 리, 산길을 따라 들어가야 닿는 곳입니다.

663년 8월, 백강 전투에서 부흥운동이 무너졌습니다.
《일본서기》는 그날을 이렇게 기록합니다.
"연기와 불꽃이 하늘을 뒤덮었고, 바닷물이 붉게 물들었다."
왜의 수군 400척이 당나라 수군에 맞섰지만 패배했습니다.
부흥운동의 마지막 불씨가 꺼졌습니다.

갈 곳 없는 사람들이 산속으로 들어왔습니다.

금빛이 남아 있는 금동관음보살입상은 손에 정병을 들고 서 있습니다.
관음보살은 고통받는 사람들의 소리를 듣고 구원하는 보살입니다.
백제 사람들은 이 보살을 깊이 믿었습니다.
나라가 무너지던 시절, 이 보살 앞에 무릎을 꿇은 사람들이 있었을 것입니다.

무량사 오층석탑은 백제 석탑 양식을 이어받은 탑으로,
지붕돌이 두텁고 기단이 육중합니다.
탁본에 남아 있는 탑의 결이 그 무게를 전합니다.
이 탑이 언제 세워졌는지 정확한 기록은 없습니다.
하지만 유민들이 모여든 이 절 마당에서
탑은 무너지지 않는 무언가로 서 있었을 것입니다.

왕도 없고, 나라도 없고, 돌아갈 집도 잃은 사람들.
그들이 이 법당 앞에 무릎을 꿇었습니다.
다시 돌아가게 해달라고 빌었을 수도 있고,
그저 오늘 밤을 버티게 해달라고 빌었을 수도 있습니다.

겨울이 깊어질수록 더 많은 사람들이 이곳을 찾았습니다.
무량사는 그 모든 이름을 기억하지 못합니다.
다만 그들이 여기 있었다는 것은, 이 탑이 증명합니다.', '[Main Theme] The Revival Movement and the Age of Refugees
[Location] Muryangsa Temple
[Sub-theme] After autumn 663 — Baekje refugees who left Sabi gather at this mountain temple
[Related Artifact] Gilt-bronze Avalokitesvara Bodhisattva, Rubbing of Muryangsa Five-Story Pagoda

Deep in Mansusan Mountain, in Oesan-myeon, Buyeo County, South Chungcheong Province — Muryangsa Temple.
Dozens of li east of Sabi, reached only by mountain trails.

In August 663, the revival movement collapsed at the Battle of Baekgang.
The Nihon Shoki records that day:
"Smoke and flames covered the sky, and the sea turned red."
400 Japanese warships met the Tang navy — and were defeated.
The last ember of the revival movement went out.

People with nowhere to go made their way into the mountains.

The Gilt-bronze Avalokitesvara — still holding traces of gold — stands holding a ritual water vessel.
Avalokitesvara is the bodhisattva who hears the cries of those in suffering and comes to their aid.
The people of Baekje held deep faith in this bodhisattva.
In the days when their kingdom crumbled, there were those who knelt before this figure.

The Five-Story Stone Pagoda of Muryangsa follows the architectural tradition of Baekje stone pagodas —
its roof stones thick, its base heavy.
The rubbing captures the texture of those stones, conveying their weight.
No precise record survives of when this pagoda was built.
But in the courtyard of this temple, where refugees gathered,
the pagoda must have stood as something that would not fall.

People without a king, without a country, without a home to return to.
They knelt before this hall of worship.
We cannot know what they prayed for.
Perhaps to return. Perhaps only to survive the night.

As winter deepened, more and more people found their way here.
Muryangsa cannot remember all their names.
But that they were here — the pagoda bears witness.', '[大テーマ] 復興運動と遺民の時代
[場所] 無量寺
[小テーマ] 663年秋以降、泗沘を去った遺民たちがこの山寺に集まってくる
[関連遺物] 金銅観音菩薩立像、無量寺五層石塔拓本

忠清南道扶余郡外山面、万寿山の深い山中に無量寺があります。
泗沘から東へ数十里、山道を辿らなければ辿り着けない場所です。

663年8月、復興運動は白江の戦いで崩壊しました。
『日本書紀』はその日をこう記しています。
「煙と炎が空を覆い、海の水が赤く染まった。」
倭の水軍400隻が唐の水軍に立ち向かいましたが、敗れました。
復興運動の最後の火が消えました。

行き場のない人々が山の中へと入っていきました。

金色がまだ残る金銅観音菩薩立像は、手に浄瓶を持って立っています。
観音菩薩は苦しみの声を聞いて救いに来る菩薩です。
百済の人々はこの菩薩を深く信仰していました。
国が崩れていくその時代に、この菩薩の前にひざまずいた人々がいたことでしょう。

無量寺五層石塔は百済石塔の様式を受け継ぐ塔で、
屋根石が厚く、基壇が重厚です。
拓本に残る塔の石肌の質感が、その重さを伝えています。
この塔がいつ建てられたのか、正確な記録はありません。
しかし遺民たちが集まったこの寺の庭で、
塔は倒れないものとして立っていたことでしょう。

王もなく、国もなく、帰るべき家も失った人々。
彼らはこの法堂の前にひざまずきました。
何を願ったのかはわかりません。
帰れますようにと願ったかもしれない。
ただ今夜を生き延びられますようにと願ったかもしれない。

冬が深まるにつれ、ますます多くの人々がここを訪れました。
無量寺は彼らすべての名を覚えていません。
しかし彼らがここにいたことは、この塔が証明しています。', '[主题] 复兴运动与遗民时代
[地点] 无量寺
[副题] 663年秋之后，离开泗沘的遗民们汇聚于这座深山寺院
[相关文物] 金铜观音菩萨立像，无量寺五层石塔拓本

忠清南道扶余郡外山面，万寿山深处，有一座无量寺。
从泗沘向东数十里，须沿山路深入方能抵达。

663年8月，复兴运动在白江之战中彻底崩溃。
《日本书纪》如此记录那一天：
"烟焰蔽天，海水尽赤。"
倭国四百艘战船与唐朝水军对阵，惨遭败北。
复兴运动最后的火种熄灭了。

无处可去的人们，走进了深山。

金铜观音菩萨立像，金光尚存，手持净瓶而立。
观音菩萨是聆听苦难众生呼声、前来拯救的菩萨。
百济人对这位菩萨怀有深厚的信仰。
在国家崩溃的岁月里，曾有人跪倒在这尊像前。

无量寺五层石塔承继了百济石塔的建筑传统，
塔顶石厚重，基坛雄浑。
拓本保留了塔石的纹理，传递着那份沉甸甸的分量。
这座塔建于何时，没有确切的记载。
但在遗民们汇聚的寺院庭院中，
这座塔必定是他们眼中永不倒塌的存在。

没有王，没有国家，没有可以归去的家园。
他们跪倒在这座殿堂前。
祈求的是什么，我们无从得知。
或许是祈愿能够回去，或许只是祈求熬过今夜。

随着寒冬渐深，越来越多的人找到了这里。
无量寺记不住他们所有人的名字。
但他们曾经来过——这座塔，见证了这一切。'),
(33, 13, 'SPECIAL', 10, 12, '부흥운동과 유민의 시대', NULL, NULL, NULL, '[대주제] 부흥운동과 유민의 시대
[장소] 구드래나루터·백마강
[소주제] 660년 10월, 복신이 왜에 사신을 보내 부여풍의 귀환을 요청하다
[연계 유물] 스에키계토기편

660년 10월.
백제가 무너진 지 두 달.

복신(福信). 백제의 장군이었던 그는 항복하지 않았습니다.
승려 도침과 함께 임존성을 거점으로 군사를 모았습니다.
《삼국사기》는 기록합니다.
"복신이 왜국에 사신을 보내어 옛 왕자 부여풍을 맞아들이기를 청하였다."

부여풍은 의자왕의 아들로, 왜에 체류하고 있었습니다.
복신은 그를 왕으로 세워 부흥운동의 구심점으로 삼으려 했습니다.

백제와 왜의 오랜 교류가 그 요청을 가능하게 했습니다.
사비도성 안 쌍북리에서 출토된 스에키계토기편은
그 관계의 증거입니다.
일본에서 만들어진 경질 토기가 백제 왕도 안에 있었다는 것,
두 나라 사이를 오간 사람들이 있었다는 것.
복신이 왜에 사신을 보낼 수 있었던 것도 그 오랜 관계 위에서였습니다.

661년, 부여풍이 귀국했습니다. 왜의 군사 지원을 약속받아 함께 왔습니다.
부흥운동은 한때 200여 성을 되찾을 만큼 기세를 올렸습니다.

그러나 내분이 일어났습니다.
부여풍이 복신을 죽였습니다. 지도부가 무너졌습니다.

663년 8월, 백강 전투.
왜의 수군 400척과 당나라 수군이 충돌했습니다.
《일본서기》는 기록합니다. "이때 백제의 나라가 이미 끊어졌다."

660년 10월, 구드래나루터에서 사신선이 떠났습니다.
항복하는 배가 아니라, 다시 싸우기 위해 떠나는 배였습니다.
그 불씨가 3년을 더 탔습니다.

스에키 토기 한 조각이 그 관계의 기억을 담고 있습니다.
백제와 왜, 두 나라 사이를 오간 사람들의 기억을.', '[Main Theme] The Revival Movement and the Age of Refugees
[Location] Gudeurae Ferry · Baengmagang River
[Sub-theme] October 660 — Boksin sends envoys to Wa requesting the return of Prince Buyeo Pung. An ember that would not go out.
[Related Artifact] Sue Ware Pottery Fragment

October 660.
Two months since Baekje fell.

Boksin. A general of Baekje — he did not surrender.
Together with the monk Dochim, he gathered forces at Imjonsong Fortress.
The Samguk Sagi records:
"Boksin sent envoys to Wa, requesting the return of the former prince Buyeo Pung."

Buyeo Pung was a son of King Uija, residing in Wa.
Boksin intended to enthrone him as the figurehead of the revival movement.

The long relationship between Baekje and Wa made that request possible.
The Sue ware pottery fragment excavated at Ssangbuk-ri, inside Sabi''s walls,
is evidence of that relationship.
Japanese-made hard pottery found within Baekje''s royal capital —
proof that people had been crossing between the two countries.
It was on the foundation of that long relationship that Boksin could send his envoys to Wa.

In 661, Buyeo Pung returned. He came with a promise of Japanese military support.
The revival movement surged, reclaiming over 200 fortresses at its peak.

But internal conflict broke out.
Buyeo Pung killed Boksin. The leadership collapsed.

August 663. The Battle of Baekgang.
400 Japanese warships met the Tang navy in battle.
The Nihon Shoki records: "At this time, the kingdom of Baekje was truly ended."

In October 660, a ship of envoys left Gudeurae Ferry.
Not a ship of surrender — a ship departing to fight again.
That ember burned for three more years.

A single fragment of Sue ware holds the memory of that bond.
The memory of the people who crossed between Baekje and Wa.', '[大テーマ] 復興運動と遺民の時代
[場所] 구드래渡し場・白馬江
[小テーマ] 660年10月、福信が倭に使者を送り、扶余豊の帰国を要請する。消えない復興の火種。
[関連遺物] 須恵器系土器片

660年10月。
百済が滅んでから二か月。

福信。百済の将軍だった彼は、降伏しませんでした。
僧侶・道琛とともに任存城を拠点に兵を集めました。
『三国史記』はこう記しています。
「福信、倭国に使者を送り、旧王子・扶余豊を迎え入れるよう請うた。」

扶余豊は義慈王の息子で、倭に滞在していました。
福信は彼を王として擁立し、復興運動の求心力にしようとしました。

百済と倭の長年にわたる交流が、その要請を可能にしました。
泗沘都城内の双北里から出土した須恵器系土器片は、
その関係の証拠です。
日本で作られた硬質の土器が百済の王都の中にあったこと、
二国の間を往来した人々がいたこと。
福信が倭に使者を送ることができたのも、その長年の関係の上に立ってのことでした。

661年、扶余豊が帰国しました。倭の軍事支援の約束を携えて来ました。
復興運動はかつて200余城を取り戻すほどの勢いを見せました。

しかし内紛が起きました。
扶余豊が福信を殺しました。指導部が崩れました。

663年8月、白江の戦い。
倭の水軍400隻と唐の水軍が衝突しました。
『日本書紀』はこう記しています。「このとき、百済の国はすでに絶えた。」

660年10月、구드래渡し場から使船が出発しました。
降伏の船ではなく、再び戦うために出発する船でした。
その火種が3年間、燃え続けました。

須恵器の土器片ひとつが、その絆の記憶を担っています。
百済と倭、二国の間を行き交った人々の記憶を。', '[主题] 复兴运动与遗民时代
[地点] 구드래渡口·白马江
[副题] 660年10月，福信遣使倭国，请求扶余丰归国。未熄的复兴之火
[相关文物] 须惠器系陶器片

660年10月。
百济灭亡后两个月。

福信。这位百济将军，没有投降。
他与僧侣道琛一起，以任存城为据点，聚集兵力。
《三国史记》记载：
"福信遣使倭国，请迎旧王子扶余丰归来。"

扶余丰是义慈王之子，当时滞留于倭国。
福信意图拥立其为王，使其成为复兴运动的核心。

百济与倭国的长久交流，使这一请求成为可能。
出土于泗沘都城内双北里的须惠器系陶器片，
正是那段关系的证据。
日本制造的硬质陶器出现在百济王都之内，
证明了两国之间往来的人们的存在。
正是在那段长久关系的基础之上，福信才得以遣使倭国。

661年，扶余丰归国，携倭国军事援助的承诺而来。
复兴运动一度夺回两百余城，气势高涨。

然而内部纷争爆发。
扶余丰杀死了福信，领导核心瓦解。

663年8月，白江之战。
倭国四百艘战船与唐朝水军激战。
《日本书纪》记载："此时，百济之国已然断绝。"

660年10月，구드래渡口驶出了一艘使船。
不是投降的船，而是为了再度奋起而出发的船。
那团火，又燃烧了三年。

一片须惠器碎片，承载着那段关系的记忆。
百济与倭国之间，往来交流的人们的记忆。');

INSERT INTO audio_file (story_id, language, file_path, duration_sec) VALUES
(1, 'ko', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-normal-normal/ko.mp3', NULL),
(1, 'en', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-normal-normal/en.mp3', NULL),
(1, 'ja', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-normal-normal/ja.mp3', NULL),
(1, 'zh', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-normal-normal/zh.mp3', NULL),
(2, 'ko', 'TODO_AUDIO_URL/audio-guides/9-국립부여박물관-normal-normal/ko.mp3', NULL),
(2, 'en', 'TODO_AUDIO_URL/audio-guides/9-국립부여박물관-normal-normal/en.mp3', NULL),
(2, 'ja', 'TODO_AUDIO_URL/audio-guides/9-국립부여박물관-normal-normal/ja.mp3', NULL),
(2, 'zh', 'TODO_AUDIO_URL/audio-guides/9-국립부여박물관-normal-normal/zh.mp3', NULL),
(3, 'ko', 'TODO_AUDIO_URL/audio-guides/10-서동요테마파크-normal-normal/ko.mp3', NULL),
(3, 'en', 'TODO_AUDIO_URL/audio-guides/10-서동요테마파크-normal-normal/en.mp3', NULL),
(3, 'ja', 'TODO_AUDIO_URL/audio-guides/10-서동요테마파크-normal-normal/ja.mp3', NULL),
(3, 'zh', 'TODO_AUDIO_URL/audio-guides/10-서동요테마파크-normal-normal/zh.mp3', NULL),
(4, 'ko', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-1-2/ko.mp3', NULL),
(4, 'en', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-1-2/en.mp3', NULL),
(4, 'ja', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-1-2/ja.mp3', NULL),
(4, 'zh', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-1-2/zh.mp3', NULL),
(5, 'ko', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-1-2/ko.mp3', NULL),
(5, 'en', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-1-2/en.mp3', NULL),
(5, 'ja', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-1-2/ja.mp3', NULL),
(5, 'zh', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-1-2/zh.mp3', NULL),
(6, 'ko', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-1-2/ko.mp3', NULL),
(6, 'en', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-1-2/en.mp3', NULL),
(6, 'ja', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-1-2/ja.mp3', NULL),
(6, 'zh', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-1-2/zh.mp3', NULL),
(7, 'ko', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-1-2/ko.mp3', NULL),
(7, 'en', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-1-2/en.mp3', NULL),
(7, 'ja', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-1-2/ja.mp3', NULL),
(7, 'zh', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-1-2/zh.mp3', NULL),
(8, 'ko', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-1-2/ko.mp3', NULL),
(8, 'en', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-1-2/en.mp3', NULL),
(8, 'ja', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-1-2/ja.mp3', NULL),
(8, 'zh', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-1-2/zh.mp3', NULL),
(9, 'ko', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-3-4/ko.mp3', NULL),
(9, 'en', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-3-4/en.mp3', NULL),
(9, 'ja', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-3-4/ja.mp3', NULL),
(9, 'zh', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-3-4/zh.mp3', NULL),
(10, 'ko', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-3-4/ko.mp3', NULL),
(10, 'en', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-3-4/en.mp3', NULL),
(10, 'ja', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-3-4/ja.mp3', NULL),
(10, 'zh', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-3-4/zh.mp3', NULL),
(11, 'ko', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-3-4/ko.mp3', NULL),
(11, 'en', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-3-4/en.mp3', NULL),
(11, 'ja', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-3-4/ja.mp3', NULL),
(11, 'zh', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-3-4/zh.mp3', NULL),
(12, 'ko', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-3-4/ko.mp3', NULL),
(12, 'en', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-3-4/en.mp3', NULL),
(12, 'ja', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-3-4/ja.mp3', NULL),
(12, 'zh', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-3-4/zh.mp3', NULL),
(13, 'ko', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-3-4/ko.mp3', NULL),
(13, 'en', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-3-4/en.mp3', NULL),
(13, 'ja', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-3-4/ja.mp3', NULL),
(13, 'zh', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-3-4/zh.mp3', NULL),
(14, 'ko', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-5-6/ko.mp3', NULL),
(14, 'en', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-5-6/en.mp3', NULL),
(14, 'ja', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-5-6/ja.mp3', NULL),
(14, 'zh', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-5-6/zh.mp3', NULL),
(15, 'ko', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-5-6/ko.mp3', NULL),
(15, 'en', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-5-6/en.mp3', NULL),
(15, 'ja', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-5-6/ja.mp3', NULL),
(15, 'zh', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-5-6/zh.mp3', NULL),
(16, 'ko', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-5-6/ko.mp3', NULL),
(16, 'en', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-5-6/en.mp3', NULL),
(16, 'ja', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-5-6/ja.mp3', NULL),
(16, 'zh', 'TODO_AUDIO_URL/audio-guides/6-궁남지-special-5-6/zh.mp3', NULL),
(17, 'ko', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-5-6/ko.mp3', NULL),
(17, 'en', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-5-6/en.mp3', NULL),
(17, 'ja', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-5-6/ja.mp3', NULL),
(17, 'zh', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-5-6/zh.mp3', NULL),
(18, 'ko', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-5-6/ko.mp3', NULL),
(18, 'en', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-5-6/en.mp3', NULL),
(18, 'ja', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-5-6/ja.mp3', NULL),
(18, 'zh', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-5-6/zh.mp3', NULL),
(19, 'ko', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-7-7/ko.mp3', NULL),
(19, 'en', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-7-7/en.mp3', NULL),
(19, 'ja', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-7-7/ja.mp3', NULL),
(19, 'zh', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-7-7/zh.mp3', NULL),
(20, 'ko', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-7-7/ko.mp3', NULL),
(20, 'en', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-7-7/en.mp3', NULL),
(20, 'ja', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-7-7/ja.mp3', NULL),
(20, 'zh', 'TODO_AUDIO_URL/audio-guides/5-부여나성-special-7-7/zh.mp3', NULL),
(21, 'ko', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-7-7/ko.mp3', NULL),
(21, 'en', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-7-7/en.mp3', NULL),
(21, 'ja', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-7-7/ja.mp3', NULL),
(21, 'zh', 'TODO_AUDIO_URL/audio-guides/7-천정대-special-7-7/zh.mp3', NULL),
(22, 'ko', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-7-7/ko.mp3', NULL),
(22, 'en', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-7-7/en.mp3', NULL),
(22, 'ja', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-7-7/ja.mp3', NULL),
(22, 'zh', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-7-7/zh.mp3', NULL),
(23, 'ko', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-7-7/ko.mp3', NULL),
(23, 'en', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-7-7/en.mp3', NULL),
(23, 'ja', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-7-7/ja.mp3', NULL),
(23, 'zh', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-7-7/zh.mp3', NULL),
(24, 'ko', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-8-9/ko.mp3', NULL),
(24, 'en', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-8-9/en.mp3', NULL),
(24, 'ja', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-8-9/ja.mp3', NULL),
(24, 'zh', 'TODO_AUDIO_URL/audio-guides/1-부소산성-special-8-9/zh.mp3', NULL),
(25, 'ko', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-8-9/ko.mp3', NULL),
(25, 'en', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-8-9/en.mp3', NULL),
(25, 'ja', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-8-9/ja.mp3', NULL),
(25, 'zh', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-8-9/zh.mp3', NULL),
(26, 'ko', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-8-9/ko.mp3', NULL),
(26, 'en', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-8-9/en.mp3', NULL),
(26, 'ja', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-8-9/ja.mp3', NULL),
(26, 'zh', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-8-9/zh.mp3', NULL),
(27, 'ko', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-8-9/ko.mp3', NULL),
(27, 'en', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-8-9/en.mp3', NULL),
(27, 'ja', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-8-9/ja.mp3', NULL),
(27, 'zh', 'TODO_AUDIO_URL/audio-guides/12-고란사-special-8-9/zh.mp3', NULL),
(28, 'ko', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-8-9/ko.mp3', NULL),
(28, 'en', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-8-9/en.mp3', NULL),
(28, 'ja', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-8-9/ja.mp3', NULL),
(28, 'zh', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-8-9/zh.mp3', NULL),
(29, 'ko', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-10-12/ko.mp3', NULL),
(29, 'en', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-10-12/en.mp3', NULL),
(29, 'ja', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-10-12/ja.mp3', NULL),
(29, 'zh', 'TODO_AUDIO_URL/audio-guides/2-낙화암-special-10-12/zh.mp3', NULL),
(30, 'ko', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-10-12/ko.mp3', NULL),
(30, 'en', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-10-12/en.mp3', NULL),
(30, 'ja', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-10-12/ja.mp3', NULL),
(30, 'zh', 'TODO_AUDIO_URL/audio-guides/3-정림사지-5층-석탑-special-10-12/zh.mp3', NULL),
(31, 'ko', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-10-12/ko.mp3', NULL),
(31, 'en', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-10-12/en.mp3', NULL),
(31, 'ja', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-10-12/ja.mp3', NULL),
(31, 'zh', 'TODO_AUDIO_URL/audio-guides/4-부여왕릉원-special-10-12/zh.mp3', NULL),
(32, 'ko', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-10-12/ko.mp3', NULL),
(32, 'en', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-10-12/en.mp3', NULL),
(32, 'ja', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-10-12/ja.mp3', NULL),
(32, 'zh', 'TODO_AUDIO_URL/audio-guides/8-무량사-부여-special-10-12/zh.mp3', NULL),
(33, 'ko', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-10-12/ko.mp3', NULL),
(33, 'en', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-10-12/en.mp3', NULL),
(33, 'ja', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-10-12/ja.mp3', NULL),
(33, 'zh', 'TODO_AUDIO_URL/audio-guides/13-구드래나루터-선착장-special-10-12/zh.mp3', NULL);

SELECT setval('story_id_seq', 33, true);
SELECT setval('audio_file_id_seq', 132, true);

COMMIT;

--
-- PostgreSQL database dump
--

\restrict 0WZgMhhQrIByQXdt148Zl1ey8u5chOl1jkNoYh5AMOidIsguYc6fLdacV8eXo9h

-- Dumped from database version 17.10 (Homebrew)
-- Dumped by pg_dump version 17.10 (Homebrew)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: spot; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (2, 'Nakhwaam Rock', '落花岩', '낙화암', '落花岩', 'MAIN', 'http://tong.visitkorea.or.kr/cms/resource/72/3335172_image2_1.jpg', '충청남도 부여군 부여읍 쌍북리', '0101000020E61000002D21AD9E54BA5F40E7F235B761254240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (1, 'Busosanseong Fortress', '扶蘇山城(ブソサンソン)', '부소산성', '扶苏山城', 'MAIN', NULL, '충청남도 부여군 부여읍 부소로 15', '0101000020E61000007BFE4A5074BA5F4057D541BF8A244240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (3, 'Jeongnimsaji Five-story Stone Pagoda', '定林寺址五重石塔', '정림사지 5층 석탑', '定林寺址五层石塔', 'MAIN', 'https://tong.visitkorea.or.kr/cms/resource/64/4063464_image2_1.jpg', '충청남도 부여군 부여읍 정림로 83', '0101000020E6100000CFFBE6A172BA5F4058402AB7CC234240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (4, 'Buyeo Royal Tombs', '扶餘王陵園(プヨワンヌンウォン)', '부여왕릉원', '扶余王陵园', 'MAIN', 'https://tong.visitkorea.or.kr/cms/resource/50/4063450_image2_1.jpg', '충청남도 부여군 부여읍 왕릉로 61', '0101000020E6100000B23B7C6366BC5F401874C5BA78234240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (5, 'Buyeo Naseong Fortress', '扶餘羅城(ブヨナソン)', '부여나성', '扶余罗城', 'MAIN', 'http://tong.visitkorea.or.kr/cms/resource/65/3038865_image2_1.JPG', '충청남도 부여군 부여읍 동문로142번길 100-11', '0101000020E6100000CF41A49A3ABC5F40C89FEB6410214240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (6, 'Gungnamji Pond', '宮南池(クンナムジ)', '궁남지', '宫南池', 'MAIN', 'https://tong.visitkorea.or.kr/cms/resource/24/4063424_image2_1.jpg', '충청남도 부여군 부여읍 궁남로 52', '0101000020E6100000E3C80F4D63BA5F40E12FD39E85224240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (7, 'Cheonjeongdae', '天政台(チョンジョンデ)', '천정대', '天政台', 'MAIN', 'http://tong.visitkorea.or.kr/cms/resource/82/3540382_image2_1.JPG', '충청남도 부여군 규암면 호암리', '0101000020E61000000D9DEA4E28BB5F40D53943C767284240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (8, 'Buyeo Muryangsa Temple', '扶餘無量寺(ムリャンサ)', '무량사(부여)', '扶余无量寺', 'MAIN', 'http://tong.visitkorea.or.kr/cms/resource/55/3560455_image2_1.jpg', '충청남도 부여군 무량로 203', '0101000020E610000004D1DC0860AC5F40B40226DC82284240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (9, 'Buyeo National Museum', '国立扶餘博物館', '국립부여박물관', '国立扶余博物馆', 'TOUR', 'http://tong.visitkorea.or.kr/cms/resource/59/3544159_image2_1.jpg', '충청남도 부여군 부여읍 금성로 5', '0101000020E610000091CB9250D0BA5F400CEF218160234240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (10, 'Seodongyo Theme Park', 'ソドンヨテーマパーク', '서동요테마파크', '薯童谣主题公园', 'TOUR', 'http://tong.visitkorea.or.kr/cms/resource/21/3588621_image2_1.jpg', '충청남도 부여군 충화면 충신로 616', '0101000020E61000006BC75A29B7B45F4092839B0E99124240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (11, 'Baekje Cultural Land', '百済文化団地', '백제문화단지', '百济文化园', 'TOUR', 'https://tong.visitkorea.or.kr/cms/resource/13/3578213_image2_1.jpg', '충청남도 부여군 규암면 백제문로 455', '0101000020E610000046F8C85C08BA5F40E3FE8D843C274240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (12, 'Goransa Temple', '皐蘭寺(コランサ)', '고란사', '皋兰寺', 'MAIN', NULL, '충청남도 부여군 부여읍 부소로 1-25', '0101000020E61000008D21B16071BA5F403109049D73254240');
INSERT INTO public.spot (id, name_en, name_jp, name_ko, name_zh, spot_type, thumbnail_url, address, location) VALUES (13, 'Gudeurae Ferry Pier', 'クドゥレ渡し場', '구드래나루터 선착장', '古德来渡口码头', 'MAIN', NULL, '충청남도 부여군 부여읍 나루터로 72', '0101000020E610000067D6574815BA5F4075BDC7851B254240');


--
-- Name: spot_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.spot_id_seq', 13, true);


--
-- PostgreSQL database dump complete
--

\unrestrict 0WZgMhhQrIByQXdt148Zl1ey8u5chOl1jkNoYh5AMOidIsguYc6fLdacV8eXo9h


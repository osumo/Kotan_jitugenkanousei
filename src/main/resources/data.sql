-- data.sql
INSERT INTO users (name, login_count, last_login_date) VALUES ('テストユーザー', 1, CURRENT_DATE);

-- その他
INSERT INTO products (name, category, price, weight, description) VALUES ('観葉植物', 'その他', 1000, 0, 'お部屋に緑を。');
INSERT INTO products (name, category, price, weight, description) VALUES ('木製の机', 'その他', 5000, 0, '丈夫な机です。');

-- 野菜
INSERT INTO products (name, category, price, weight, description) VALUES ('トマトの種', '野菜', 200, 0, '真っ赤なトマトが育ちます。');
INSERT INTO products (name, category, price, weight, description) VALUES ('キュウリの種', '野菜', 150, 0, 'みずみずしいキュウリです。');

-- 魚
INSERT INTO products (name, category, price, weight, description) VALUES ('サケ', '魚', 800, 2000, '脂の乗ったサケです。');
INSERT INTO products (name, category, price, weight, description) VALUES ('タラ', '魚', 600, 1500, '淡白な味わいのタラです。');

-- どうぶつ
INSERT INTO products (name, category, price, weight, description) VALUES ('ひつじ', 'どうぶつ', 10000, 0, 'もこもこのひつじです。');
INSERT INTO products (name, category, price, weight, description) VALUES ('うし', 'どうぶつ', 50000, 0, 'ミルクがたくさん取れるうしです。');

-- ボス
INSERT INTO boss (name, hp, max_hp) VALUES ('巨大イカ', 10000, 10000);
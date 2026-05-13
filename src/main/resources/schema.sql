-- schema.sql
-- 他のテーブルは状況に応じてDROPしても良いが、usersは保持する
DROP TABLE IF EXISTS coupons;
DROP TABLE IF EXISTS garden_plants;
DROP TABLE IF EXISTS room_items;
DROP TABLE IF EXISTS inventory;
DROP TABLE IF EXISTS boss;
DROP TABLE IF EXISTS products;

-- usersテーブルは存在しない場合のみ作成する
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    login_count INT DEFAULT 0,
    last_login_date DATE,
    avatar_x INT DEFAULT 5,
    avatar_y INT DEFAULT 5
);

CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL, -- 'その他', '野菜', '魚', 'どうぶつ'
    price INT NOT NULL,
    weight INT DEFAULT 0, -- 魚の重さ（グラム）
    description TEXT
);

CREATE TABLE inventory (
    id SERIAL PRIMARY KEY,
    user_id INT REFERENCES users(id),
    product_id INT REFERENCES products(id),
    purchased_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE room_items (
    id SERIAL PRIMARY KEY,
    inventory_id INT REFERENCES inventory(id),
    x INT DEFAULT 5,
    y INT DEFAULT 5
);

CREATE TABLE garden_plants (
    id SERIAL PRIMARY KEY,
    inventory_id INT REFERENCES inventory(id),
    planted_login_count INT NOT NULL
);

CREATE TABLE boss (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    hp INT NOT NULL,
    max_hp INT NOT NULL
);

CREATE TABLE coupons (
    id SERIAL PRIMARY KEY,
    user_id INT REFERENCES users(id),
    amount INT NOT NULL,
    is_used BOOLEAN DEFAULT FALSE
);
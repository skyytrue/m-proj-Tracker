CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Таблица привычек
CREATE TABLE habits (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Лог выполнения привычек
CREATE TABLE habit_logs (
    id SERIAL PRIMARY KEY,
    habit_id INT NOT NULL REFERENCES habits(id) ON DELETE CASCADE,
    date DATE NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('DONE', 'SKIPPED', 'MISSED')),
    note TEXT,
    created_at TIMESTAMP DEFAULT NOW(),
    UNIQUE (habit_id, date) -- чтобы не дублировать записи за один день
);

-- Лог настроения
CREATE TABLE mood_logs (
     id SERIAL PRIMARY KEY,
     user_id INT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
     date DATE NOT NULL,
     mood INT CHECK (mood BETWEEN 1 AND 5), -- шкала 1–5
     note TEXT,
     created_at TIMESTAMP DEFAULT NOW(),
     UNIQUE (user_id, date) -- 1 запись настроения на день
);
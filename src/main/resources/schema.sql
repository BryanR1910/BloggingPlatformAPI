    CREATE TABLE IF NOT EXISTS post(
        id SERIAL PRIMARY KEY,
        title VARCHAR(255) NOT NULL,
        content TEXT NOT NULL,
        category VARCHAR(255) NOT NULL,
        tags TEXT[],
        created_at TIMESTAMP NOT NULL,
        updated_at TIMESTAMP
    );
CREATE TABLE artists (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    type VARCHAR(20) NOT NULL
);

CREATE TABLE albums (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    artist_id BIGINT NOT NULL REFERENCES artists(id),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE album_cover_images (
    id BIGSERIAL PRIMARY KEY,
    album_id BIGINT NOT NULL REFERENCES albums(id),
    object_key VARCHAR(400) NOT NULL,
    original_filename VARCHAR(300),
    content_type VARCHAR(120),
    size_bytes BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(200) NOT NULL
);

CREATE TABLE refresh_tokens (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    token VARCHAR(500) NOT NULL UNIQUE,
    expires_at TIMESTAMP NOT NULL,
    revoked BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE regionais (
    regional_id BIGSERIAL PRIMARY KEY,
    external_id INTEGER NOT NULL,
    nome VARCHAR(200) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_regionais_external_id ON regionais(external_id);

INSERT INTO artists (name, type) VALUES
('Serj Tankian', 'SINGER'),
('Mike Shinoda', 'SINGER'),
('Michel Telo', 'SINGER'),
('Guns N'' Roses', 'BAND');

INSERT INTO albums (title, artist_id) VALUES
('Harakiri', 1),
('Black Blooms', 1),
('The Rough Dog', 1),
('The Rising Tied', 2),
('Post Traumatic', 2),
('Post Traumatic EP', 2),
('Where''d You Go', 2),
('Bem Sertanejo', 3),
('Bem Sertanejo - O Show (Ao Vivo)', 3),
('Bem Sertanejo - (1a Temporada) - EP', 3),
('Use Your Illusion I', 4),
('Use Your Illusion II', 4),
('Greatest Hits', 4);

-- senha: admin123
INSERT INTO users (username, password_hash) VALUES
('admin', '$2a$10$9PkcDXWb3cE7AtuLOQW5s.O0bGTcY2FfngJb6r1u8SVtwC5T0nO5e');

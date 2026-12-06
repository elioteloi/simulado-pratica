CREATE TABLE salas (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    localizacao VARCHAR(200) NOT NULL,
    capacidade INTEGER NOT NULL CHECK (capacidade > 0),
    ativa BOOLEAN NOT NULL
);

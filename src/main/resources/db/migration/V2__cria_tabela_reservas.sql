CREATE TABLE reservas (
    id BIGSERIAL PRIMARY KEY,
    responsavel VARCHAR(150) NOT NULL,
    email_responsavel VARCHAR(255) NOT NULL,
    quantidade_participantes INTEGER NOT NULL CHECK (quantidade_participantes > 0),
    data_hora_inicio TIMESTAMP NOT NULL,
    data_hora_fim TIMESTAMP NOT NULL,
    finalidade VARCHAR(500) NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('AGENDADA', 'CANCELADA', 'CONCLUIDA')),
    sala_id BIGINT NOT NULL REFERENCES salas(id),
    CONSTRAINT ck_reservas_periodo CHECK (data_hora_inicio < data_hora_fim)
);
CREATE INDEX idx_reservas_sala_periodo ON reservas(sala_id, data_hora_inicio, data_hora_fim);

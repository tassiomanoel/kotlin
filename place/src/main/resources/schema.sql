CREATE TABLE IF NOT EXISTS pessoas (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INTEGER NOT NULL CHECK (idade > 0 AND idade <= 120),
    endereco VARCHAR(255) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    renda_mensal DECIMAL(10,2) NOT NULL CHECK (renda_mensal >= 0),
    estado_civil VARCHAR(50) NOT NULL
);
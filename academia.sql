CREATE TABLE tb_aluno (
    alu_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_nome   VARCHAR(50) NOT NULL,
    alu_senha  TEXT NOT nullif()
);

CREATE TABLE tb_musculo (
    mus_codigo      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    mus_musculoalvo TEXT NOT NULL UNIQUE,
    mus_regiao      TEXT NOT NULL
);

CREATE TABLE tb_exercicios (
    exc_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    exc_nome   TEXT   NOT NULL UNIQUE,
    mus_codigo BIGINT NOT NULL REFERENCES tb_musculo
);

CREATE TABLE tb_ficha (
    fic_codigo     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo     BIGINT      NOT NULL REFERENCES tb_aluno,
    fic_divisao    VARCHAR(20) NOT NULL, -- texto livre: 'ABC', 'FULL_BODY'...
    fic_frequencia SMALLINT    NOT NULL CHECK (fic_frequencia BETWEEN 1 AND 7),
    UNIQUE (fic_codigo, alu_codigo)
);

CREATE TABLE tb_ficha_exercicio (
    ficexc_codigo        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fic_codigo           BIGINT      NOT NULL REFERENCES tb_ficha,
    exc_codigo           BIGINT      NOT NULL REFERENCES tb_exercicios,
    ficexc_treino        VARCHAR(10) NOT NULL DEFAULT 'A', -- só identifica o treino
    fic_ordemexc         SMALLINT    NOT NULL,
    fic_excseries        SMALLINT    NOT NULL,
    fic_excrepeticoes    SMALLINT    NOT NULL,
    fic_exctempodescanso SMALLINT    NOT NULL -- segundos
);

CREATE TABLE tb_hist_ficha_aluno (
    hisfic_codigo       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo          BIGINT NOT NULL,
    fic_codigo          BIGINT NOT NULL,
    histfic_data_inicio DATE   NOT NULL, -- date para salvar apenas DD/MM/YYYY
    histfic_data_fim    DATE, -- NULL = ficha ativa
    FOREIGN KEY (fic_codigo, alu_codigo) REFERENCES tb_ficha (fic_codigo, alu_codigo),
    CHECK (histfic_data_fim >= histfic_data_inicio)
);

CREATE UNIQUE INDEX uq_ficha_ativa
    ON tb_hist_ficha_aluno (alu_codigo)
    WHERE histfic_data_fim IS NULL;

-- marca o dia de um treino.
CREATE TABLE tb_treino (
    tre_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo BIGINT NOT NULL REFERENCES tb_aluno,
    fic_codigo BIGINT NOT NULL REFERENCES tb_ficha, -- pode ser a de um amigo
    tre_data   DATE   NOT NULL
);
-- marca a carga de um exercício em um dia de treino.
CREATE TABLE tb_treino_serie (
    tre_codigo     BIGINT       NOT NULL REFERENCES tb_treino,
    exc_codigo     BIGINT       NOT NULL REFERENCES tb_exercicios,
    ser_numero     SMALLINT     NOT NULL,
    ser_repeticoes SMALLINT     NOT NULL,
    ser_peso       NUMERIC(5,2) NOT NULL,
    PRIMARY KEY (tre_codigo, exc_codigo, ser_numero)
);
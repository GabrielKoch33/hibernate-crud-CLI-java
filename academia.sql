CREATE TABLE tb_aluno (
    alu_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_nome   VARCHAR(50) NOT NULL,
    alu_senha  TEXT NOT NULL,
    alu_email  TEXT NOT NULL
);

CREATE TABLE tb_musculo (
    mus_codigo                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    mus_nome_musculo_principal TEXT NOT NULL UNIQUE,
    mus_regiao                 TEXT NOT NULL
);

CREATE TABLE tb_exercicios (
    exc_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    exc_nome   TEXT   NOT NULL UNIQUE,
    mus_codigo BIGINT,        -- NULL permitido: se o músculo for apagado, o exercício permanece sem vínculo (ON DELETE SET NULL)
    CONSTRAINT fk_exercicios_musculo
        FOREIGN KEY (mus_codigo) REFERENCES tb_musculo (mus_codigo)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE tb_ficha (
    fic_codigo     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo     BIGINT      NOT NULL,
    fic_divisao    VARCHAR(20) NOT NULL, -- texto livre: 'ABC', 'FULL_BODY'...
    fic_frequencia SMALLINT    NOT NULL CHECK (fic_frequencia BETWEEN 1 AND 7),
    UNIQUE (fic_codigo, alu_codigo),
    CONSTRAINT fk_ficha_aluno
        FOREIGN KEY (alu_codigo) REFERENCES tb_aluno (alu_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE tb_ficha_exercicio (
    fic_exc_codigo         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fic_codigo             BIGINT      NOT NULL,
    exc_codigo             BIGINT      NOT NULL,
    fic_exc_treino         VARCHAR(10) NOT NULL DEFAULT 'A', -- só identifica o treino
    fic_exc_ordem          SMALLINT    NOT NULL,
    fic_exc_series         SMALLINT    NOT NULL,
    fic_exc_repeticoes     SMALLINT    NOT NULL,
    fic_exc_tempo_descanso SMALLINT    NOT NULL, -- segundos
    CONSTRAINT fk_ficha_exercicio_ficha
        FOREIGN KEY (fic_codigo) REFERENCES tb_ficha (fic_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_ficha_exercicio_exercicio
        FOREIGN KEY (exc_codigo) REFERENCES tb_exercicios (exc_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE tb_hist_ficha_aluno (
    hist_fic_codigo      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo           BIGINT NOT NULL,
    fic_codigo           BIGINT,          -- NULL permitido: se a ficha for apagada, o histórico permanece sem vínculo com ela
    hist_fic_data_inicio DATE NOT NULL,   -- date para salvar apenas DD/MM/YYYY
    hist_fic_data_fim    DATE,            -- NULL = ficha ativa
    -- 1) Apagar o aluno apaga todo o histórico dele
    CONSTRAINT fk_hist_ficha_aluno_aluno
        FOREIGN KEY (alu_codigo) REFERENCES tb_aluno (alu_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    -- 2) Apagar a ficha NÃO apaga o histórico; apenas zera fic_codigo
    CONSTRAINT fk_hist_ficha_aluno_ficha
        FOREIGN KEY (fic_codigo) REFERENCES tb_ficha (fic_codigo)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CHECK (hist_fic_data_fim >= hist_fic_data_inicio)
);

CREATE UNIQUE INDEX uq_ficha_ativa
    ON tb_hist_ficha_aluno (alu_codigo)
    WHERE hist_fic_data_fim IS NULL;

-- marca o dia de um treino.
CREATE TABLE tb_treino (
    tre_codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alu_codigo BIGINT NOT NULL,
    fic_codigo BIGINT,        -- pode ser a de um amigo; NULL permitido se a ficha for apagada (ON DELETE SET NULL)
    tre_data   DATE   NOT NULL,
    CONSTRAINT fk_treino_aluno
        FOREIGN KEY (alu_codigo) REFERENCES tb_aluno (alu_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_treino_ficha
        FOREIGN KEY (fic_codigo) REFERENCES tb_ficha (fic_codigo)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);
-- marca a carga de um exercício em um dia de treino.
CREATE TABLE tb_treino_serie (
    tre_codigo     BIGINT       NOT NULL,
    exc_codigo     BIGINT       NOT NULL,
    ser_numero     SMALLINT     NOT NULL DEFAULT 0,
    ser_repeticoes SMALLINT     NOT NULL DEFAULT 0,
    ser_peso       NUMERIC(5,2) NOT NULL DEFAULT 0,
    PRIMARY KEY (tre_codigo, exc_codigo, ser_numero),
    CONSTRAINT fk_treino_serie_treino
        FOREIGN KEY (tre_codigo) REFERENCES tb_treino (tre_codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_treino_serie_exercicio
        FOREIGN KEY (exc_codigo) REFERENCES tb_exercicios (exc_codigo)
        ON DELETE NO ACTION
        ON UPDATE CASCADE
);

ALTER TABLE tb_aluno
ADD CONSTRAINT uq_alu_email UNIQUE (alu_email);
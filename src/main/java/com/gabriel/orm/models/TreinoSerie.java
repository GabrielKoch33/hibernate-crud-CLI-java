package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "tb_treino_serie")
public class TreinoSerie {
    // ajustar quando ver relacionamentos (compõe a PK: tre_codigo, exc_codigo, ser_numero)
    private Treino treino;

    // ajustar quando ver relacionamentos (compõe a PK: tre_codigo, exc_codigo, ser_numero)
    private Exercicio exercicio;

    // compõe a PK: (tre_codigo, exc_codigo, ser_numero)
    @Column(
            name = "ser_numero",
            nullable = false
    )
    private short serSequencia;

    @Column(
            name = "ser_repeticoes",
            nullable = false
    )
    private short repeticoes;

    @Column(
            name = "ser_peso",
            nullable = false,
            precision = 5,
            scale = 2
    )
    private BigDecimal peso;

    public TreinoSerie(Treino treino, Exercicio exercicio, short serSequencia, short repeticoes, BigDecimal peso) {
        setTreino(treino);
        setExercicio(exercicio);
        setSerSequencia(serSequencia);
        setRepeticoes(repeticoes);
        setPeso(peso);
    }

    public TreinoSerie() {}

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public void setSerSequencia(short serSequencia) {
        this.serSequencia = serSequencia;
    }

    public void setRepeticoes(short repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }
}

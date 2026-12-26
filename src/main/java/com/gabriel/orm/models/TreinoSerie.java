package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "tb_treino_serie")
public class TreinoSerie {

    @EmbeddedId
    private TreinoSerieId id;

    // ajustar quando ver relacionamentos (compõe a PK: tre_codigo, exc_codigo, ser_numero)
    @MapsId("treinoId")
    private Treino treino;

    // ajustar quando ver relacionamentos (compõe a PK: tre_codigo, exc_codigo, ser_numero)
    @MapsId("exercicioId")
    private Exercicio exercicio;

    @Column(name = "ser_repeticoes", nullable = false)
    private short repeticoes;

    @Column(name = "ser_peso", nullable = false, precision = 5, scale = 2)
    private BigDecimal peso;

    public TreinoSerie(TreinoSerieId id, Treino treino, Exercicio exercicio, short repeticoes, BigDecimal peso) {
        this.id = id;
        setTreino(treino);
        setExercicio(exercicio);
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

    public void setRepeticoes(short repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public short getSerieNumero() {
        return id.getSerieNumero();
    }
}

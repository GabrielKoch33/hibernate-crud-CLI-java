package com.gabriel.orm.models;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
/**
 * Uma das abordagens para mapear chaves compostas de uma tabela, é usar a anotação
 * Embeddable, dessa forma apenas precisamos ter na TreinoSerie um atributo sendo
 * um TreinoSerieId.
 * <br></br><br></br>
 * Outra abordagem é usar o @IdClass, onde dentro de TreinoSerie adicionamos três
 * atributos representando as chaves de TreinoSerieId (cada um é um int/short/long
 * representando uma FK real, marcados com @Id)
 * **/
public class TreinoSerieId implements Serializable {
    private Treino treino;
    private Exercicio exercicio;
    private short serSequencia;

    public TreinoSerieId() {
    }

    public TreinoSerieId(Treino treino, Exercicio exercicio, short serSequencia) {
        this.treino = treino;
        this.exercicio = exercicio;
        this.serSequencia = serSequencia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TreinoSerieId exc = (TreinoSerieId) o;
        return getSerSequencia() == exc.getSerSequencia() &&
                Objects.equals(getTreino(), exc.getTreino()) &&
                Objects.equals(getExercicio().getId(), exc.getExercicio().getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTreino().getId(), getExercicio().getId(), getSerSequencia());
    }
}

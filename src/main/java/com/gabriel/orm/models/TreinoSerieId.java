package com.gabriel.orm.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

/**
 * Uma das abordagens para mapear chaves compostas de uma tabela, é usar a anotação
 * Embeddable, dessa forma apenas precisamos ter na TreinoSerie um atributo sendo
 * um TreinoSerieId.
 * <br></br><br></br>
 * Outra abordagem é usar o @IdClass, onde dentro de TreinoSerie adicionamos três
 * atributos representando as chaves de TreinoSerieId (cada um é um int/short/long
 * representando uma FK real, marcados com @Id)
 * **/
@Getter
@Setter
@Embeddable // diz a JPA que essa classe fará parte de outra como atributo
public class TreinoSerieId implements Serializable {

    @Column(name = "tre_codigo", nullable = false)
    private Long treinoId;

    @Column(name = "exc_codigo", nullable = false)
    private Long exercicioId;

    @Column(name = "ser_numero", nullable = false)
    private short serieNumero;

    public TreinoSerieId() {
    }

    public TreinoSerieId(Long treino, Long exercicio, short serieNumero) {
        this.treinoId = treino;
        this.exercicioId = exercicio;
        this.serieNumero = serieNumero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        var exc = (TreinoSerieId) o;
        return Objects.equals(getTreinoId(), exc.getTreinoId()) &&
                Objects.equals(getExercicioId(), exc.getExercicioId()) &&
                Objects.equals(getSerieNumero(), exc.getSerieNumero());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTreinoId(), getExercicioId(), getSerieNumero());
    }
}

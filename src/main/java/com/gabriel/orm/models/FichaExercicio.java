package com.gabriel.orm;

import com.gabriel.orm.models.Ficha;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FichaExercicio {
    private long id;
    private Ficha ficha;
    private Exercicio exercicio;
    private String treino = "A";
    private short ordemExercicio;
    private short series;
    private short repeticoes;
    private short tempoDescanso;

    public FichaExercicio(
            long id,
            Ficha ficha,
            Exercicio exercicio,
            String treino,
            short ordemExercicio,
            short series,
            short repeticoes,
            short tempoDescanso
    ) {
        this.id = id;
        this.ficha = ficha;
        this.exercicio = exercicio;
        this.treino = treino;
        this.ordemExercicio = ordemExercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.tempoDescanso = tempoDescanso;
    }

    public FichaExercicio() {}
}

package com.gabriel.orm;

import com.gabriel.orm.models.Exercicio;
import com.gabriel.orm.models.Treino;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TreinoSerie {
    private Treino treino;
    private Exercicio exercicio;
    private short numero;
    private short repeticoes;
    private BigDecimal peso;

    public TreinoSerie(Treino treino, Exercicio exercicio, short numero, short repeticoes, BigDecimal peso) {
        this.treino = treino;
        this.exercicio = exercicio;
        this.numero = numero;
        this.repeticoes = repeticoes;
        this.peso = peso;
    }

    public TreinoSerie() {}
}

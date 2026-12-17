package com.gabriel.orm;

import com.gabriel.orm.models.Aluno;
import com.gabriel.orm.models.Ficha;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Treino {
    private long id;
    private Aluno aluno;
    private Ficha ficha;
    private LocalDate data;

    public Treino(long id, Aluno aluno, Ficha ficha, LocalDate data) {
        this.id = id;
        this.aluno = aluno;
        this.ficha = ficha;
        this.data = data;
    }

    public Treino() {}
}

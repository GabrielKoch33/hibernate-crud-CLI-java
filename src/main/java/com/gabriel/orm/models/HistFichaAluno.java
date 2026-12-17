package com.gabriel.orm;

import com.gabriel.orm.models.Aluno;
import com.gabriel.orm.models.Ficha;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class HistFichaAluno {
    private long id;
    private Aluno aluno;
    private Ficha ficha;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    public HistFichaAluno(long id, Aluno aluno, Ficha ficha, LocalDate dataInicio, LocalDate dataFim) {
        this.id = id;
        this.aluno = aluno;
        this.ficha = ficha;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public HistFichaAluno() {}
}

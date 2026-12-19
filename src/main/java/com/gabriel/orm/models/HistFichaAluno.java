package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Entity
@Table(name = "tb_hist_ficha_aluno")
public class HistFichaAluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "hist_fic_codigo",
            unique = true,
            nullable = false
    )
    private Long id;

    // ajustar quando ver relacionamentos
    private Aluno aluno;

    // ajustar quando ver relacionamentos
    private Ficha ficha;

    @Column(
            name = "hist_fic_data_inicio",
            nullable = false
    )
    private LocalDate dataInicio;

    @Column(
            name = "hist_fic_data_fim"
    )
    private LocalDate dataFim;

    public HistFichaAluno(Long id, Aluno aluno, Ficha ficha, LocalDate dataInicio, LocalDate dataFim) {
        this.id = id;
        setAluno(aluno);
        setFicha(ficha);
        setDataInicio(dataInicio);
        setDataFim(dataFim);
    }

    public HistFichaAluno() {}

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setFicha(Ficha ficha) {
        this.ficha = ficha;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }
}

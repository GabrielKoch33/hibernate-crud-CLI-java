package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Entity
@Table(name = "tb_treino")
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "tre_codigo",
            unique = true,
            nullable = false
    )
    private Long id;

    // ajustar quando ver relacionamentos
    private Aluno aluno;

    // ajustar quando ver relacionamentos
    private Ficha ficha;

    @Column(
            name = "tre_data",
            nullable = false
    )
    private LocalDate data;

    public Treino(Long id, Aluno aluno, Ficha ficha, LocalDate data) {
        this.id = id;
        setAluno(aluno);
        setFicha(ficha);
        setData(data);
    }

    public Treino() {}

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setFicha(Ficha ficha) {
        this.ficha = ficha;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}

package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "tb_ficha")
public class Ficha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "fic_codigo",
            unique = true,
            nullable = false
    )
    private Long id;

    // ajustar quando ver relacionamentos
    @ManyToOne
    private Aluno aluno;

    @Column(
            name = "fic_divisao",
            nullable = false,
            length = 20
    )
    private String divisao;

    @Column(
            name = "fic_frequencia",
            nullable = false
    )
    private short frequencia;

    public Ficha(Long id, Aluno aluno, String divisao, short frequencia) {
        this.id = id;
        setAluno(aluno);
        setDivisao(divisao);
        setFrequencia(frequencia);
    }

    public Ficha() {}

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setDivisao(String divisao) {
        this.divisao = divisao;
    }

    public void setFrequencia(short frequencia) {
        this.frequencia = frequencia;
    }
}

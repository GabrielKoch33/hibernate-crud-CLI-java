package com.gabriel.orm.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Aluno {
    private long id;
    private String nome;

    public Aluno(long idAluno, String nome) {
        this.id = idAluno;
        this.nome = nome;
    }

    public Aluno() {}
}

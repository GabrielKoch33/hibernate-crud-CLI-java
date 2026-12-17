package com.gabriel.orm;

import com.gabriel.orm.models.Aluno;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ficha {
    private long id;
    private Aluno aluno;
    private String divisao;
    private short frequencia;

    public Ficha(long id, Aluno aluno, String divisao, short frequencia) {
        this.id = id;
        this.aluno = aluno;
        this.divisao = divisao;
        this.frequencia = frequencia;
    }

    public Ficha() {}
}

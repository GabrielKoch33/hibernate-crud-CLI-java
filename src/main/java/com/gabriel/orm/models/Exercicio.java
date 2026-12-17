package com.gabriel.orm.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Exercicio {
    private long id;
    private String nome;
    private Musculo musculo;

    public Exercicio(long id, String nome, Musculo musculo) {
        this.id = id;
        this.nome = nome;
        this.musculo = musculo;
    }

    public Exercicio() {}
}

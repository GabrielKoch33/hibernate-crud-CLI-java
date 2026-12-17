package com.gabriel.orm.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Musculo {
    private long id;
    private String musculoAlvo;
    private String regiao;

    public Musculo(long id, String musculoAlvo, String regiao) {
        this.id = id;
        this.musculoAlvo = musculoAlvo;
        this.regiao = regiao;
    }

    public Musculo() {}
}

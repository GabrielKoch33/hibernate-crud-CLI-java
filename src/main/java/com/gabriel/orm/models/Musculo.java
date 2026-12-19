package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "tb_musculo")
public class Musculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "mus_codigo",
            unique = true,
            nullable = false
    )
    private Long id;

    @Column(
            name = "mus_nome_musculo_principal",
            unique = true,
            nullable = false
    )
    private String musculoAlvo;

    @Column(
            name = "mus_regiao",
            nullable = false
    )
    private String regiao;

    public Musculo() {}

    public Musculo(Long id, String musculoAlvo, String regiao) {
        this();
        this.id = id;
        setMusculoAlvo(musculoAlvo);
        setRegiao(regiao);
    }

    public void setMusculoAlvo(String musculoAlvo) {
        this.musculoAlvo = musculoAlvo;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

}

package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_exercicios")
public class Exercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exc_codigo", unique = true, nullable = false)
    private Long id;

    @Column(name = "exc_nome", nullable = false, unique = true)
    private String nome;

    // ajustar quando ver relacionamentos
    private Musculo musculo;

    public Exercicio() {}

    public Exercicio(Long id, String nome, Musculo musculo) {
        this.id = id;
        setNome(nome);
        setMusculo(musculo);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMusculo(Musculo musculo) {
        this.musculo = musculo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != getClass()) return false;

        var exc = (Exercicio) o;

        return Objects.equals(getId(), exc.getId()) &&
                Objects.equals(getNome(), exc.getNome()) &&
                Objects.equals(getMusculo().getId(), exc.getMusculo().getId());

    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, musculo.getId());
    }

}

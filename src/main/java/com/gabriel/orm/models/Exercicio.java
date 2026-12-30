package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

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

    @ManyToOne(
            fetch = FetchType.LAZY, // em histórico ficha, não é interessante ter exercícios carregados
            optional = true         // Permite null: se o músculo for apagado, o exercício permanece (ON DELETE SET NULL)
    )
    @JoinColumn(name = "mus_codigo", nullable = true)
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
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oClass = o instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : o.getClass();

        Class<?> thisClass = this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : getClass();

        if (thisClass != oClass) return false;
        var other = (Exercicio) o;
        return getId() != null &&
                Objects.equals(getId(), other.getId()) &&
                Objects.equals(getNome(), other.getNome());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }

}

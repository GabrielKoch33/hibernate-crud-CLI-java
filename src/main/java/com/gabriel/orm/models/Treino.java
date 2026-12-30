package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_treino")
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tre_codigo", unique = true, nullable = false)
    private Long id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(name = "alu_codigo", nullable = false)
    private Aluno aluno;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = true // Permite null: se a ficha for apagada, o treino permanece (ON DELETE SET NULL)
    )
    @JoinColumn(name = "fic_codigo", nullable = true)
    private Ficha ficha;

    @Column(name = "tre_data", nullable = false)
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oClass = o instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : o.getClass();

        Class<?> thisClass = this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : getClass();

        if (thisClass != oClass) return false;
        var other = (Treino) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

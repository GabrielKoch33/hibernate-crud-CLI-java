package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_ficha")
public class Ficha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fic_codigo", unique = true, nullable = false)
    private Long id;

    @ManyToOne( // Lado dono (N:1): muitas fichas pertencem a um aluno (atenção: default é EAGER)
            fetch = FetchType.EAGER,
            optional = false
    )
    @JoinColumn(name = "alu_codigo", nullable = false) // Nome exato da coluna FK em tb_ficha (sem name, o JPA gera aluno_alu_codigo)
    private Aluno aluno;

    @Column(name = "fic_divisao", nullable = false, length = 20)
    private String divisao;

    @Column(name = "fic_frequencia", nullable = false)
    private short frequencia;

    @OneToMany(
            mappedBy = "ficha",
            fetch = FetchType.LAZY
    )
    private List<FichaExercicio> fichaExercicios = new ArrayList<>();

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oClass = o instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : o.getClass();

        Class<?> thisClass = this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass() : getClass();

        if (thisClass != oClass) return false;
        var other = (Ficha) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

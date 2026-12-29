package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_hist_ficha_aluno")
public class HistFichaAluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hist_fic_codigo", unique = true, nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "alu_codigo")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "fic_codigo")
    private Ficha ficha;

    @Column(name = "hist_fic_data_inicio", nullable = false)
    private LocalDate dataInicio;

    @Column(name = "hist_fic_data_fim")
    private LocalDate dataFim;

    public HistFichaAluno(Long id, Aluno aluno, Ficha ficha, LocalDate dataInicio, LocalDate dataFim) {
        this.id = id;
        setAluno(aluno);
        setFicha(ficha);
        setDataInicio(dataInicio);
        setDataFim(dataFim);
    }

    public HistFichaAluno() {}

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setFicha(Ficha ficha) {
        this.ficha = ficha;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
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
        var other = (HistFichaAluno) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

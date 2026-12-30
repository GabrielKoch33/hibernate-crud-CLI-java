package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_ficha_exercicio")
public class FichaExercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fic_exc_codigo", unique = true, nullable = false)
    private Long id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(name = "fic_codigo", nullable = false)
    private Ficha ficha;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(name = "exc_codigo", nullable = false)
    private Exercicio exercicio;

    @Column(name = "fic_exc_treino", nullable = false, length = 10)
    private String treino = "A";

    @Column(name = "fic_exc_ordem", nullable = false)
    private short ordemExercicio;

    @Column(name = "fic_exc_series", nullable = false)
    private short series;

    @Column(name = "fic_exc_repeticoes", nullable = false)
    private short repeticoes;

    @Column(name = "fic_exc_tempo_descanso", nullable = false)
    private short tempoDescanso;

    public FichaExercicio(
            Long id,
            Ficha ficha,
            Exercicio exercicio,
            String treino,
            short ordemExercicio,
            short series,
            short repeticoes,
            short tempoDescanso
    ) {
        this.id = id;
        setFicha(ficha);
        setExercicio(exercicio);
        setTreino(treino);
        setOrdemExercicio(ordemExercicio);
        setSeries(series);
        setRepeticoes(repeticoes);
        setTempoDescanso(tempoDescanso);
    }

    public FichaExercicio() {}

    public void setFicha(Ficha ficha) {
        this.ficha = ficha;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public void setTreino(String treino) {
        this.treino = treino;
    }

    public void setOrdemExercicio(short ordemExercicio) {
        this.ordemExercicio = ordemExercicio;
    }

    public void setSeries(short series) {
        this.series = series;
    }

    public void setRepeticoes(short repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setTempoDescanso(short tempoDescanso) {
        this.tempoDescanso = tempoDescanso;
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
        var other = (FichaExercicio) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

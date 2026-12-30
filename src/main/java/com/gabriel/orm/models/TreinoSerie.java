package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Entity
@Table(name = "tb_treino_serie")
public class TreinoSerie {

    @EmbeddedId // Usa uma classe @Embeddable para ser PK composta da entidade
    private TreinoSerieId id;

    @MapsId("treinoId") // Sincroniza a FK com o campo treinoId dentro de TreinoSerieId (evita coluna duplicada)
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(name = "tre_codigo", nullable = false)
    private Treino treino;

    @MapsId("exercicioId") // Sincroniza a FK com o campo exercicioId dentro de TreinoSerieId
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(name = "exc_codigo", nullable = false)
    private Exercicio exercicio;

    @Column(name = "ser_repeticoes", nullable = false)
    private short repeticoes;

    @Column(name = "ser_peso", nullable = false, precision = 5, scale = 2) // precision: total de dígitos; scale: casas decimais
    private BigDecimal peso;

    public TreinoSerie(TreinoSerieId id, Treino treino, Exercicio exercicio, short repeticoes, BigDecimal peso) {
        this.id = id;
        setTreino(treino);
        setExercicio(exercicio);
        setRepeticoes(repeticoes);
        setPeso(peso);
    }

    public TreinoSerie() {}

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public void setRepeticoes(short repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public short getSerieNumero() {
        return id != null ? id.getSerieNumero() : 0;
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
        var other = (TreinoSerie) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

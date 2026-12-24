package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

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

    // ajustar quando ver relacionamentos
    private Aluno aluno;

    // ajustar quando ver relacionamentos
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
        if (o == this) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Treino treino = (Treino) o;
        return Objects.equals(getId(), treino.getId()) &&
                Objects.equals(getAluno(), treino.getAluno()) &&
                Objects.equals(getFicha().getId(), treino.getFicha().getId()) &&
                Objects.equals(getData(), treino.getData());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getAluno(), getFicha().getId(), getData());
    }
}

package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.util.List;
import java.util.Objects;

@Getter
@Entity // Indica que os objetos dessa classe podem ser persistidos no banco de dados
@Table (name = "tb_aluno")
public class Aluno {
    @Id                                                 // define que esse atributo representa uma PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // define como ela é gerada, identity o id é gerenciado pelo banco
    @Column(name = "alu_codigo", nullable = false, unique = true) // nullable: padrão true; unique: padrão false
    private Long id;

    @Column(name = "alu_nome", nullable = false, length = 50) // length representa o varchar
    private String nome;

    @Column(name = "alu_senha", nullable = false)
    private String senha;

    @Column(name = "alu_email", unique = true, nullable = false)
    private String email;

    public Aluno() {

    }

    public Aluno(Long idAluno, String nome,String email, String senha) {
        Objects.requireNonNull(nome);
        Objects.requireNonNull(email);
        Objects.requireNonNull(senha);
        this.id = idAluno;
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public void setNome(String nome) throws IllegalArgumentException{
        if (nome.isBlank())
            throw new IllegalArgumentException();
        this.nome = nome;
    }

    public void setSenha(String senha) throws IllegalArgumentException {
        if (senha.isBlank() || senha.length() < 8)
            throw new IllegalArgumentException();
        this.senha = senha;
    }

    public void setEmail(String email) throws IllegalArgumentException{
        if (email.isBlank() || !email.contains("@"))
            throw new IllegalArgumentException();
        this.email = email;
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
        var other = (Aluno) o;
        return getId() != null && Objects.equals(getId(), other.getId());
    }

    @Override
    public int hashCode() {
        return this instanceof HibernateProxy proxy ?
                proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}

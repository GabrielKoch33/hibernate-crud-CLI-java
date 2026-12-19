package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.List;

@Getter
@Entity // Indica que os objetos dessa classe podem ser persistidos no banco de dados
@Table (name = "tb_aluno")
public class Aluno {
    @Id                                                 // define que esse atributo representa uma PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // define como ela é gerada, identity o id é gerenciado pelo banco
    @Column(
            name = "alu_codigo",
            nullable = false,  // por padrão é true
            unique = true      // por padrao é false
    )
    private Long id;

    @Column(
            name = "alu_nome",
            nullable = false,
            length = 50 // representa o varchar
    )
    private String nome;

    @Column(
            name = "alu_senha",
            nullable = false
    )
    private String senha;

    @Column(
            name = "alu_email",
            unique = true,
            nullable = false
    )
    private String email;

    @OneToMany
    private List<Ficha> fichas;

    public Aluno() {}

    public Aluno(Long idAluno, String nome,String email, String senha) {
        this();
        this.id = idAluno;
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public void setNome(String nome) throws IllegalArgumentException{
        if (isStringNullOrBlank(nome))
            throw new IllegalArgumentException();
        this.nome = nome;
    }

    public void setSenha(String senha) throws IllegalArgumentException {
        if (isStringNullOrBlank(senha) || senha.length() < 8)
            throw new IllegalArgumentException();
        this.senha = senha;
    }

    public void setEmail(String email) throws IllegalArgumentException{
        if (isStringNullOrBlank(email) || !email.contains("@"))
            throw new IllegalArgumentException();
        this.email = email;
    }

    public void addFicha(Ficha ficha) throws IllegalArgumentException{
        this.fichas.add(ficha);
    }

    public List<Ficha> getFichas() {
        return List.copyOf(fichas);
    }

    /**
     * @param field campo do tipo que string que será validado
     * **/
    private boolean isStringNullOrBlank(String field) {
        return field == null || field.isBlank();
    }
}

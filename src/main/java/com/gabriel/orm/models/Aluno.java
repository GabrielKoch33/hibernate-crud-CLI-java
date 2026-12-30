package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Entity                   // Indica que a classe é possível persistir no banco (entidade JPA)
@Table(name = "tb_aluno") // Define o nome da tabela mapeada (padrão: nome da classe)
public class Aluno {
    @Id                                                           // Define o atributo como Primary Key (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)           // ID gerado pelo banco (autoincremento/identity)
    @Column(name = "alu_codigo", nullable = false, unique = true) // Mapeia a coluna; nullable: padrão true; unique: padrão false
    private Long id;

    @Column(name = "alu_nome", nullable = false, length = 50) // length define o tamanho do VARCHAR
    private String nome;

    @Column(name = "alu_senha", nullable = false)
    private String senha;

    @Column(name = "alu_email", unique = true, nullable = false)
    private String email;

    @OneToMany(
            mappedBy = "aluno",        // Lado inverso (1); aponta para o atributo aluno em Ficha; evita tabela intermediária gerada pelo Hibernate(aluno_ficha)
            fetch = FetchType.LAZY,    // Evita carregar todas as fichas sempre que buscar um aluno
            cascade = CascadeType.ALL, // Regra do sistema: apagar o aluno também apaga suas fichas (cuidado: ALL inclui REMOVE!)
            orphanRemoval = true       // Ao remover uma ficha desta lista, o JPA remove a mesma do banco (sem apagar o histórico, pois Ficha não cascateia REMOVE para HistFichaAluno)
    )
    private List<Ficha> fichas = new ArrayList<>();

    @OneToMany(
            mappedBy = "aluno",        // Lado inverso (1); aponta para o atributo aluno em HistFichaAluno
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, // Regra do sistema: apagar o aluno também apaga todo o histórico dele (espelha ON DELETE CASCADE em alu_codigo)
            orphanRemoval = true       // Remove o registro do banco se for retirado desta coleção
    )
    private List<HistFichaAluno> historicos = new ArrayList<>();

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

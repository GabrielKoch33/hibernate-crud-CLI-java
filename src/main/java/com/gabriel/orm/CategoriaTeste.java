package com.gabriel.orm.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity // Marca a classe como uma entidade JPA mapeada para uma tabela
@Table(name = "tb_categoria") // Define o nome da tabela no banco
public class CategoriaTeste {

    @Id // Chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Equivalente ao GENERATED ALWAYS AS IDENTITY no PostgreSQL
    @Column(name = "cat_codigo")
    private Long id;

    @Column(name = "cat_nome", length = 50, nullable = false, unique = true)
    private String nome;

    @Column(name = "cat_descricao", columnDefinition = "TEXT")
    private String descricao;

    // Lado inverso (não cria coluna na tb_categoria): "categoria" é o nome do atributo na classe CategoriaTeste
    @OneToMany(mappedBy = "categoria", fetch = FetchType.LAZY)
    private List<CategoriaTeste> produtos = new ArrayList<>();

    // Construtor vazio obrigatório pela especificação JPA
    public CategoriaTeste() {
    }

    public CategoriaTeste(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }
}
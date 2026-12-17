package com.gabriel.orm;

import com.gabriel.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "tb_produto")
public class ProdutoTeste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pro_codigo")
    private Long id;

    @Column(name = "pro_nome", length = 100, nullable = false)
    private String nome;

    // Para valores monetários/decimais (equivale a NUMERIC(10, 2) no PostgreSQL)
    @Column(name = "pro_preco", precision = 10, scale = 2, nullable = false)
    private BigDecimal preco;

    @Column(name = "pro_estoque", nullable = false)
    private Integer estoque;

    // LocalDate mapeia diretamente para DATE no PostgreSQL
    @Column(name = "pro_data_cadastro", nullable = false)
    private LocalDate dataCadastro;

    @Column(name = "pro_ativo", nullable = false)
    private Boolean ativo = true;

    // Muitos produtos para uma categoria (dono da chave estrangeira)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cat_codigo", nullable = false) // Nome da coluna FK na tb_produto
    private CategoriaTeste categoria;

    // Construtor vazio obrigatório pela JPA
    public ProdutoTeste() {
    }

    public ProdutoTeste(String nome, BigDecimal preco, Integer estoque, LocalDate dataCadastro, CategoriaTeste categoria) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.dataCadastro = dataCadastro;
        this.categoria = categoria;
    }
}
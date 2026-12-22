package com.gabriel.orm;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PersistenceConfiguration;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;

public class example {

    // @Table: define o nome da tabela
    @Entity
    @Table(name = "produtos")
    public static class Produto {

        // @Id: chave primária
        // @GeneratedValue: o valor é gerado automaticamente.
        // IDENTITY usa o autoincremento do banco.
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // @Column: configura a coluna (NOT NULL e tamanho máximo)
        @Column(nullable = false, length = 100)
        private String nome;

        // precision e scale: DECIMAL(10,2) no banco
        @Column(nullable = false, precision = 10, scale = 2)
        private BigDecimal preco;

        // O JPA exige um construtor sem argumentos (public ou protected)
        protected Produto() {
        }

        Produto(String nome, BigDecimal preco) {
            this.nome = nome;
            this.preco = preco;
        }

        Long getId() {
            return id;
        }

        void setPreco(BigDecimal preco) {
            this.preco = preco;
        }

        @Override
        public String toString() {
            return "Produto{id=" + id + ", nome=" + nome + ", preco=" + preco + "}";
        }
    }

    public static void main(String[] args) {
        // PersistenceConfiguration (JPA 3.2): configura a persistência em código,
        // substituindo o arquivo persistence.xml.
        // createEntityManagerFactory(): cria a fábrica de EntityManagers. É um objeto
        // pesado, criado uma única vez na aplicação. O try fecha a fábrica no final.
        try (EntityManagerFactory emf = new PersistenceConfiguration("loja")
                // managedClass(): registra a entidade que o Hibernate vai gerenciar
                .managedClass(Produto.class)
                // Dados de conexão JDBC
                .property(PersistenceConfiguration.JDBC_URL, "jdbc:h2:mem:loja")
                .property(PersistenceConfiguration.JDBC_USER, "sa")
                .property(PersistenceConfiguration.JDBC_PASSWORD, "")
                // Gera as tabelas a partir das entidades (apague isso em um banco real)
                .property(PersistenceConfiguration.SCHEMAGEN_DATABASE_ACTION, "drop-and-create")
                // Propriedades do Hibernate: mostram o SQL gerado, já formatado
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .createEntityManagerFactory()) {

            Long id = criar(emf, "Teclado", new BigDecimal("150.00"));
            criar(emf, "Mouse", new BigDecimal("80.00"));

            buscarPorId(emf, id);
            listarTodos(emf);
            atualizarPreco(emf, id, new BigDecimal("129.90"));
            remover(emf, id);
            listarTodos(emf);
        }
    }

    // ===================== CREATE =====================
    static Long criar(EntityManagerFactory emf, String nome, BigDecimal preco) {
        Produto produto = new Produto(nome, preco); // estado NEW: o JPA ainda não o conhece

        // persist(): torna o objeto MANAGED (gerenciado) e agenda o INSERT
        emTransacao(emf, em -> em.persist(produto));

        System.out.println("Criado: " + produto);
        return produto.getId(); // o id foi preenchido pelo Hibernate
    }

    // ===================== READ (um) =====================
    static void buscarPorId(EntityManagerFactory emf, Long id) {
        // createEntityManager(): abre um EntityManager, que controla as entidades
        // (contexto de persistência). Equivale à Session do Hibernate.
        try (EntityManager em = emf.createEntityManager()) {
            // find(): faz o SELECT pela chave primária; retorna null se não existir
            Produto produto = em.find(Produto.class, id);
            System.out.println("Encontrado: " + produto);
        }
    }

    // ===================== READ (todos) =====================
    static void listarTodos(EntityManagerFactory emf) {
        try (EntityManager em = emf.createEntityManager()) {
            // createQuery(): cria uma consulta JPQL, que usa nomes de classes e
            // atributos Java, e não de tabelas e colunas.
            // getResultList(): executa a consulta e devolve a lista
            List<Produto> produtos = em
                    .createQuery("SELECT p FROM Produto p ORDER BY p.nome", Produto.class)
                    .getResultList();

            System.out.println("Lista: " + produtos);
        }
    }

    // ===================== UPDATE =====================
    static void atualizarPreco(EntityManagerFactory emf, Long id, BigDecimal novoPreco) {
        emTransacao(emf, em -> {
            Produto produto = em.find(Produto.class, id); // objeto MANAGED
            if (produto != null) {
                // Dirty checking: basta alterar o objeto gerenciado. No commit, o
                // Hibernate detecta a mudança e gera o UPDATE sozinho.
                // (merge() só é necessário para objetos DETACHED, fora do contexto.)
                produto.setPreco(novoPreco);
                System.out.println("Atualizado: " + produto);
            }
        });
    }

    // ===================== DELETE =====================
    static void remover(EntityManagerFactory emf, Long id) {
        emTransacao(emf, em -> {
            Produto produto = em.find(Produto.class, id);
            if (produto != null) {
                // remove(): marca a entidade como REMOVED e agenda o DELETE.
                // Só funciona com uma entidade MANAGED, por isso o find() antes.
                em.remove(produto);
                System.out.println("Removido: " + produto);
            }
        });
    }

    // ===================== TRANSAÇÃO =====================
    static void emTransacao(EntityManagerFactory emf, Consumer<EntityManager> acao) {
        try (EntityManager em = emf.createEntityManager()) {
            // getTransaction(): obtém a transação deste EntityManager
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();      // inicia a transação
                acao.accept(em); // executa persist, alteração ou remove
                tx.commit();     // sincroniza com o banco (flush) e confirma
            } catch (RuntimeException e) {
                // isActive() + rollback(): desfaz tudo se algo falhar
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }
}


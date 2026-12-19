package com.gabriel.orm;

import com.gabriel.orm.models.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        // guarda os dados e configurações necessárias para gerar a conexão
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("academia-pu");
        // encapsula a conexão
        EntityManager em = emf.createEntityManager();

        Aluno aluno = new Aluno(null, "Gabriel", "abc123@gmail.com", "wasd123");

        // para realizar operações, as mesmas devem estar dentro de uma transação
        em.getTransaction().begin();
        em.persist(aluno);
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}

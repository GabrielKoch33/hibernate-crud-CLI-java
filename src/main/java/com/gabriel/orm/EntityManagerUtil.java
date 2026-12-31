package com.gabriel.orm;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

/**
 * Classe auxiliar para controlar as principais operações exigidas para manipulação do banco de dados
 * **/
public class EntityManagerUtil {

    private static final String PERSISTENCE_UNIT = "academia-pu";

    private static EntityManagerFactory emf;

    private EntityManagerUtil() {}

    private static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        return emf;
    }

    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void startTransaction(EntityManager em) {
        if (em != null) {
            em.getTransaction().begin();
        }
    }

    public static void commitTransaction(EntityManager em) {
        if (em != null) {
            EntityTransaction emTransaction = em.getTransaction();
            if (emTransaction.isActive()) {
                emTransaction.commit();
            }
        }
    }

    /**
     * Durante transações ao banco de dados podem acontecer exceções, para isso é necessário
     * reverter as alterações com objetivo de garantir atomicidade
     * **/
    public static void rollbackTransaction(EntityManager em) {
        if (em != null) {
            EntityTransaction emTransaction = em.getTransaction();
            if (emTransaction.isActive()) {
                emTransaction.rollback();
            }
        }
    }

    public static void closeEntityManager(EntityManager em) {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }

    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

}

package com.gabriel.orm.service;

import com.gabriel.orm.EntityManagerUtil;
import com.gabriel.orm.dao.AlunoDAO;
import com.gabriel.orm.models.Aluno;
import jakarta.persistence.EntityManager;
import com.gabriel.orm.dao.AlunoDAOImpl;
import jakarta.persistence.PersistenceException;

import java.util.Optional;

public class AlunoService {

    private static final AlunoDAO alunoDAO = new AlunoDAOImpl();

    public AlunoService() {}

    public Aluno realizarLogin(String email, String senha) {
        String jpql = "SELECT a FROM Aluno a " +
                      "WHERE a.email = :email AND a.senha = :senha";
        EntityManager em = null;
        try {
            em = EntityManagerUtil.getEntityManager();
            EntityManagerUtil.startTransaction(em);


            em.find(Aluno, null, )

            EntityManagerUtil.commitTransaction(em);
        }
        catch (IllegalStateException | PersistenceException e) {
            if (em != null) EntityManagerUtil.rollbackTransaction(em);
        }
        finally {
            EntityManagerUtil.closeEntityManager(em);
        }
    }
}

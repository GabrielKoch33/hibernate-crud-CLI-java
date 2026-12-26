package com.gabriel.orm;

import com.gabriel.orm.models.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManager emMain = null;
        try{
            emMain = EntityManagerUtil.getEntityManager();
            EntityManagerUtil.startTransaction(emMain);

            // faz algo bem sql e bem maneiro

            EntityManagerUtil.commitTransaction(emMain);
        }
        catch (Exception e) {
            EntityManagerUtil.rollbackTransaction(emMain);
        }
        finally {
            EntityManagerUtil.closeEntityManager(emMain);
        }
        EntityManagerUtil.closeEntityManagerFactory();
        //agy --conversation=efa3bee1-a4d7-45ec-885c-8f620b0252f2
    }
}

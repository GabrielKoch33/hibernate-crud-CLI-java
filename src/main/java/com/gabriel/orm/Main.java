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
        //Resume with -c (or command below):
        //agy --conversation=b35ce845-20d5-4a17-88b7-18420fc04e43
    }
}

package com.gabriel.orm;

import jakarta.persistence.EntityManager;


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
        //
    }
}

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
            System.out.println("deu erro");
            EntityManagerUtil.rollbackTransaction(emMain);
        }
        finally {
            EntityManagerUtil.closeEntityManager(emMain);
        }
        EntityManagerUtil.closeEntityManagerFactory();

//        1. Continuar a conversa mais recente do projeto:
//                agy -c
//                        (ou agy --continue)
//        2. Retomar exatamente esta conversa pelo ID:
//        agy --conversation efa3bee1-a4d7-45ec-885c-8f620b0252f2
//                (também funciona com agy -r ou agy --resume no lugar de --conversation)
//        3. Escolher pela lista dentro do agy:
//                Abra o agy normalmente e digite:
//                  /resume
//                (ou /switch / /conversation; dentro do seletor, Ctrl+F alterna entre lista simples e agrupada por workspace)
//        4. Listar conversas salvas direto pelo terminal:
//        agy conversations list
    }
}

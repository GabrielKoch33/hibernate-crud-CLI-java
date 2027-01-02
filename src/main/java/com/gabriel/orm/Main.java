package com.gabriel.orm;

import com.gabriel.orm.presentation.MenuAcesso;

public class Main {
    public static void main(String[] args) {
        try {
            new MenuAcesso().exibir();
        }
        finally {
            EntityManagerUtil.closeEntityManagerFactory();
        }
    }
}

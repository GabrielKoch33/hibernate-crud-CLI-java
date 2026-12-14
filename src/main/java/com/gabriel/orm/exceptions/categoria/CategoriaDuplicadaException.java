package com.gabriel.orm.exceptions.categoria;

public class CategoriaDuplicadaException extends CategoriaException {
    public CategoriaDuplicadaException() {
        super("[ERRO] Campo: 'categoria' - Motivo: categoria já existe em nossa base de dados! Duplicadas não são permitidas");
    }
}

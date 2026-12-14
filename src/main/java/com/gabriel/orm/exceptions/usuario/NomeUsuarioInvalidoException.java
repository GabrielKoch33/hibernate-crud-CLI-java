package com.gabriel.orm.exceptions.usuario;

public class NomeUsuarioInvalidoException extends UsuarioException {
    public NomeUsuarioInvalidoException() {
        super("[ERRO] Campo: 'nome' - Motivo: usuários não podem existir sem nome!");
    }
}
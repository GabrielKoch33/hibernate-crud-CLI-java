package com.gabriel.orm;

import com.gabriel.orm.exceptions.usuario.UsuarioNaoEncontradoException;

public class Sessao {
    private Long usuarioLogadoId;

    public void logOff () {
        this.usuarioLogadoId = null;
    }

    public Long getUserId() {
        if (usuarioLogadoId == null) {
            throw new UsuarioNaoEncontradoException();
        }
        return this.usuarioLogadoId;
    }

}

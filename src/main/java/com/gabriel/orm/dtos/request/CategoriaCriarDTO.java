package com.gabriel.orm.dtos.request;

import com.gabriel.orm.exceptions.categoria.NomeCategoriaVazioException;
import com.gabriel.orm.exceptions.transacao.UsuarioCriadorException;
import com.gabriel.orm.models.Usuario;

public record CategoriaCriarDTO(String nome, boolean padrao, Usuario usuarioCriador) {

    public CategoriaCriarDTO {
        if (nome == null || nome.isBlank())
            throw new NomeCategoriaVazioException();

        if ((padrao && usuarioCriador != null) || (!padrao && usuarioCriador == null))
            throw new UsuarioCriadorException();
    }
}

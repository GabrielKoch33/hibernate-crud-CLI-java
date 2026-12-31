package com.gabriel.orm.presentation;

import com.gabriel.orm.models.Aluno;

/**
 * Mantém o estado do aluno autenticado na sessão CLI atual.
 */
public final class SessaoUsuario {

    private Aluno alunoLogado;

    public void iniciar(Aluno aluno) {
        this.alunoLogado = aluno;
    }

    public void encerrar() {
        this.alunoLogado = null;
    }

    public boolean estaLogado() {
        return alunoLogado != null;
    }

    public Aluno getAlunoLogado() {
        return alunoLogado;
    }

    public String getDescricaoUsuario() {
        if (alunoLogado == null) {
            return "Não autenticado";
        }
        return alunoLogado.getNome() + " (" + alunoLogado.getEmail() + ")";
    }
}

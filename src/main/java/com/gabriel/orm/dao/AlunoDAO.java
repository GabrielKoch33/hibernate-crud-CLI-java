package com.gabriel.orm.dao;

import com.gabriel.orm.models.Aluno;

import java.util.Optional;

public interface AlunoDAO {

    void salvar(Aluno a);

    Optional<Aluno> findByEmailAndSenha(String email, String senha);

    void atualizar(Aluno a);
}

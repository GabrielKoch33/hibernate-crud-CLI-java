package com.gabriel.orm.dao;

public interface FichaDAO {

    void salvar();

    void atualizar();

    void excluir();

    // ================================================
    //              tb_ficha_exercicio
    // ================================================

    /**Adiciona relacionamento NxN**/
    void vincularExercicio();

    /**Exclui relacionamento NxN**/
    void desvincularExercicio();

    /**Usado para alterar dados como ordem, series, repetições, tempo de descanso**/
    void atualizarExercicio();

    // ================================================
    //               tb_hist_ficha_aluno
    // ================================================

    void salvarHistorico();

    void atualizarHistorico();

    void excluirHistorico();
}

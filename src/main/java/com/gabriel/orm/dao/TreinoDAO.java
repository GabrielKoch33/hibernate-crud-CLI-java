package com.gabriel.orm.dao;

public interface TreinoDAO {

    void salvar();

    void atualizar();

    void excluir();

    // ================================================
    //               tb_treino_serie
    // ================================================

    void salvarTreinoSerie();

    void atualizarTreinoSerie();

    void excluirTreinoSerie();

}

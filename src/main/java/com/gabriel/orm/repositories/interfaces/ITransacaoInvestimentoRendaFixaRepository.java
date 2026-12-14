package com.gabriel.orm.repositories.interfaces;

import com.gabriel.orm.exceptions.DataAccessException;
import com.gabriel.orm.models.TransacaoInvestimentoRendaFixa;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRendaFixaRepository {

    TransacaoInvestimentoRendaFixa save(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoRendaFixa investimentoRendaFixa) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoInvestimentoRendaFixa> findById(Connection conn, Long id) throws DataAccessException;
}

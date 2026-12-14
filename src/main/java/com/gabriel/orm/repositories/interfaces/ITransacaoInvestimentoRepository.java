package com.gabriel.orm.repositories.interfaces;

import com.gabriel.orm.exceptions.DataAccessException;
import com.gabriel.orm.models.TransacaoInvestimento;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRepository {

    TransacaoInvestimento save(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoInvestimento> findById(Connection conn, Long id) throws DataAccessException;
}

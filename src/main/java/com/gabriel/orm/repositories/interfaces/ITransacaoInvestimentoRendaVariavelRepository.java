package com.gabriel.orm.repositories.interfaces;

import com.gabriel.orm.exceptions.DataAccessException;
import com.gabriel.orm.models.TransacaoInvestimentoRendaVariavel;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRendaVariavelRepository {

    TransacaoInvestimentoRendaVariavel save(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimentoRendaVariavel investimentoRendaVariavel) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoInvestimentoRendaVariavel> findById(Connection conn, Long id) throws DataAccessException;
}

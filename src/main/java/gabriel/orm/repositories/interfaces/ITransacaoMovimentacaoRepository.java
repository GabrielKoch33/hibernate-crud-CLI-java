package gabriel.orm.repositories.interfaces;

import gabriel.orm.exceptions.DataAccessException;
import gabriel.orm.models.TransacaoMovimentacao;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoMovimentacaoRepository {

    TransacaoMovimentacao save(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;

    int update(Connection conn, TransacaoMovimentacao transacaoMovimentacao) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoMovimentacao> findById(Connection conn, Long id) throws DataAccessException;
}

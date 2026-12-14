package gabriel.orm.repositories.interfaces;

import gabriel.orm.exceptions.DataAccessException;
import gabriel.orm.models.TransacaoInvestimento;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoInvestimentoRepository {

    TransacaoInvestimento save(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException;

    int update(Connection conn, TransacaoInvestimento transacaoInvestimento) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoInvestimento> findById(Connection conn, Long id) throws DataAccessException;
}

package gabriel.orm.repositories.interfaces;

import gabriel.orm.exceptions.DataAccessException;
import gabriel.orm.models.TransacaoCofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ITransacaoCofrinhoRepository {

    TransacaoCofrinho save(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException;

    int update(Connection conn, TransacaoCofrinho transacaoCofrinho) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<TransacaoCofrinho> findById(Connection conn, Long id) throws DataAccessException;
}

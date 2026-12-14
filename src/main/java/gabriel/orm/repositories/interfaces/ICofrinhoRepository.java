package gabriel.orm.repositories.interfaces;

import gabriel.orm.exceptions.DataAccessException;
import gabriel.orm.models.Cofrinho;

import java.sql.Connection;
import java.util.Optional;

public interface ICofrinhoRepository {

    Cofrinho save(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int update(Connection conn, Cofrinho cofrinho) throws DataAccessException;

    int deleteById(Connection conn, Long id) throws DataAccessException;

    Optional<Cofrinho> findById(Connection conn, Long id) throws DataAccessException;
}

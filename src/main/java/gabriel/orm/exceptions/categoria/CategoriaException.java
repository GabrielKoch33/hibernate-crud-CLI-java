package gabriel.orm.exceptions.categoria;

import gabriel.orm.exceptions.EconomizaException;

public abstract class CategoriaException extends EconomizaException {
    protected CategoriaException(String message) {
        super(message);
    }
}

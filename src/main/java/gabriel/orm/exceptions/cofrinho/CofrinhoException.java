package gabriel.orm.exceptions.cofrinho;

import gabriel.orm.exceptions.EconomizaException;

public abstract class CofrinhoException extends EconomizaException {
    protected CofrinhoException(String message) {
        super(message);
    }
}

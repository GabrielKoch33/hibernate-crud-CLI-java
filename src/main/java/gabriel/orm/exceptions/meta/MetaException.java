package gabriel.orm.exceptions.meta;

import gabriel.orm.exceptions.EconomizaException;

public abstract class MetaException extends EconomizaException {
    protected MetaException(String message) {
        super(message);
    }
}

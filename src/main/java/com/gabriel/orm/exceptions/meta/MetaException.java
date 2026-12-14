package com.gabriel.orm.exceptions.meta;

import com.gabriel.orm.exceptions.EconomizaException;

public abstract class MetaException extends EconomizaException {
    protected MetaException(String message) {
        super(message);
    }
}

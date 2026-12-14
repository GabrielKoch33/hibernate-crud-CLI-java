package com.gabriel.orm.exceptions.transacao;

import com.gabriel.orm.exceptions.EconomizaException;

public abstract class TransacaoException extends EconomizaException {
    protected TransacaoException(String message) {
        super(message);
    }
}

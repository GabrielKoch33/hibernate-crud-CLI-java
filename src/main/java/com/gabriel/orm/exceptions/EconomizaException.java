package com.gabriel.orm.exceptions;

public abstract class EconomizaException extends RuntimeException {
    protected EconomizaException(String message) {
        super(message);
    }
}

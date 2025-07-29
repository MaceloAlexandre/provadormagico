package com.integration.daoshiStore.core.user.exceptions;

import com.integration.daoshiStore.core.exceptions.ControlidException;

public class UsernameExistException extends ControlidException {
    public UsernameExistException() {
        super("no user found");
    }

    public UsernameExistException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

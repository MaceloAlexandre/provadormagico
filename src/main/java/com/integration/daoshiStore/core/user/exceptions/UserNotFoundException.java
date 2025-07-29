package com.integration.daoshiStore.core.user.exceptions;

import com.integration.daoshiStore.core.exceptions.ControlidException;

public class UserNotFoundException extends ControlidException {
    public UserNotFoundException() {
        super("no user found");
    }

    public UserNotFoundException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

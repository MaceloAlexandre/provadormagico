package com.integration.daoshiStore.core.user.exceptions;

import com.integration.daoshiStore.core.exceptions.ControlidException;

public class UsersNotFoundException extends ControlidException {
    public UsersNotFoundException() {
        super("no users found");
    }

    public UsersNotFoundException(String additionalMessage) {
        super("no users found: " + additionalMessage);
    }
}

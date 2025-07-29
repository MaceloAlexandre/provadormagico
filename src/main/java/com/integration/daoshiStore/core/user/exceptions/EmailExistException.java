package com.integration.daoshiStore.core.user.exceptions;

import com.integration.daoshiStore.core.exceptions.ControlidException;

public class EmailExistException extends ControlidException {
    public EmailExistException() {
        super("Email already register");
    }

    public EmailExistException(String additionalMessage) {
        super("Email already register: " + additionalMessage);
    }
}

package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.ControlidException;

public class EmailExistException extends ControlidException {
    public EmailExistException() {
        super("Email already register");
    }

    public EmailExistException(String additionalMessage) {
        super("Email already register: " + additionalMessage);
    }
}

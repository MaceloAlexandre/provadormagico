package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.ControlidException;

public class UsernameExistException extends ControlidException {
    public UsernameExistException() {
        super("no user found");
    }

    public UsernameExistException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

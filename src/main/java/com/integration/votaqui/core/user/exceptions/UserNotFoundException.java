package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.ControlidException;

public class UserNotFoundException extends ControlidException {
    public UserNotFoundException() {
        super("no user found");
    }

    public UserNotFoundException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

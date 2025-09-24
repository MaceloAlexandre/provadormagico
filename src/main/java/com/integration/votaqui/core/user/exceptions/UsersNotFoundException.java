package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.ControlidException;

public class UsersNotFoundException extends ControlidException {
    public UsersNotFoundException() {
        super("no users found");
    }

    public UsersNotFoundException(String additionalMessage) {
        super("no users found: " + additionalMessage);
    }
}

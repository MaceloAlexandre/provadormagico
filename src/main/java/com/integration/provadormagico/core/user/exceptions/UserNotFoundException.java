package com.integration.provadormagico.core.user.exceptions;

import com.integration.provadormagico.core.exceptions.VotaAquiException;

public class UserNotFoundException extends VotaAquiException {
    public UserNotFoundException() {
        super("no user found");
    }

    public UserNotFoundException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

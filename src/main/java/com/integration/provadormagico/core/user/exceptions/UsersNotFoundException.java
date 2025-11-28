package com.integration.provadormagico.core.user.exceptions;

import com.integration.provadormagico.core.exceptions.VotaAquiException;

public class UsersNotFoundException extends VotaAquiException {
    public UsersNotFoundException() {
        super("no users found");
    }

    public UsersNotFoundException(String additionalMessage) {
        super("no users found: " + additionalMessage);
    }
}

package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.VotaAquiException;

public class UsernameExistException extends VotaAquiException {
    public UsernameExistException() {
        super("no user found");
    }

    public UsernameExistException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

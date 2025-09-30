package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.VotaAquiException;

public class UserNotFoundException extends VotaAquiException {
    public UserNotFoundException() {
        super("no user found");
    }

    public UserNotFoundException(String additionalMessage) {
        super("no user found: " + additionalMessage);
    }
}

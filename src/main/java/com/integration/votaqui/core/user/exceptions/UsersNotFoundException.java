package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.VotaAquiException;

public class UsersNotFoundException extends VotaAquiException {
    public UsersNotFoundException() {
        super("no users found");
    }

    public UsersNotFoundException(String additionalMessage) {
        super("no users found: " + additionalMessage);
    }
}

package com.integration.provadormagico.core.user.exceptions;

import com.integration.provadormagico.core.exceptions.VotaAquiException;

public class EmailExistException extends VotaAquiException {
    public EmailExistException() {
        super("Email already register");
    }

    public EmailExistException(String additionalMessage) {
        super("Email already register: " + additionalMessage);
    }
}

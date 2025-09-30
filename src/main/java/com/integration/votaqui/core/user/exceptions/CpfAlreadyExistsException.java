package com.integration.votaqui.core.user.exceptions;

import com.integration.votaqui.core.exceptions.VotaAquiException;

public class CpfAlreadyExistsException extends VotaAquiException {
    public CpfAlreadyExistsException() {
        super("CPF already register");
    }

    public CpfAlreadyExistsException(String additionalMessage) {
        super("CPF already register: " + additionalMessage);
    }
}
package com.integration.provadormagico.core.user.exceptions;

import com.integration.provadormagico.core.exceptions.VotaAquiException;

public class TelefoneAlreadyExistsException extends VotaAquiException {
    public TelefoneAlreadyExistsException() {
        super("Telefone already in use");
    }

    public TelefoneAlreadyExistsException(String additionalMessage) {
        super("Telefone alredy in use: " + additionalMessage);
    }
}
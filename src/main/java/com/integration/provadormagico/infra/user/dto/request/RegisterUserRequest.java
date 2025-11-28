package com.integration.provadormagico.infra.user.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RegisterUserRequest(@NotBlank String username, @NotBlank String email, @NotBlank String telefone,
                                  @NotBlank String password) {
}

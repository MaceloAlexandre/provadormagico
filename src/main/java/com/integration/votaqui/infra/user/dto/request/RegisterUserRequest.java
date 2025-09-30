package com.integration.votaqui.infra.user.dto.request;

import com.integration.votaqui.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterUserRequest(@NotBlank String name, @NotBlank String username, @NotBlank String email, @NotBlank String cpf,
                                  @NotBlank String password) {
}

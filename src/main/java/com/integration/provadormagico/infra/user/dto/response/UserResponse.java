package com.integration.provadormagico.infra.user.dto.response;

import com.integration.provadormagico.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserResponse(
        @NotBlank String username,
        @NotBlank String email,
        @NotBlank String telefone,
        @NotNull UserType userType,
        @NotNull Integer credits
) {}

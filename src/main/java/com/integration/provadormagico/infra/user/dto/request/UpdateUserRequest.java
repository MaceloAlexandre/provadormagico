package com.integration.provadormagico.infra.user.dto.request;

import com.integration.provadormagico.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequest(@NotBlank String username, @NotBlank String email,
                                @NotNull UserType userType) {
}

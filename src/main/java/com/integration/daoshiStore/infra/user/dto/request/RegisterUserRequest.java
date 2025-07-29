package com.integration.daoshiStore.infra.user.dto.request;

import com.integration.daoshiStore.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterUserRequest(@NotBlank String name, @NotBlank String username, @NotBlank String email,
                                  @NotBlank String password, @NotNull UserType userType) {
}

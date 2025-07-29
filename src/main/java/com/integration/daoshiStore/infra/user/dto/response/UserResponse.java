package com.integration.daoshiStore.infra.user.dto.response;

import com.integration.daoshiStore.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserResponse(@NotBlank Long id, @NotBlank String name, @NotBlank String username, @NotBlank String email, @NotNull UserType userType) {
}

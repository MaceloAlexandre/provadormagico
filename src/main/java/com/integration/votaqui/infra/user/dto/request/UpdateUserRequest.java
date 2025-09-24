package com.integration.votaqui.infra.user.dto.request;

import com.integration.votaqui.core.user.UserType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequest(@NotBlank String name, @NotBlank String username, @NotBlank String email,
                                @NotNull UserType userType) {
}

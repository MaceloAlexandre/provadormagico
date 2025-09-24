package com.integration.votaqui.infra.user.dto.response;

import jakarta.validation.constraints.NotBlank;

public record LoginResponse(@NotBlank String token) {
}

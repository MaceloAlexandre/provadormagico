package com.integration.votaqui.infra.categorie.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriasRequest(@NotBlank String name) {
}

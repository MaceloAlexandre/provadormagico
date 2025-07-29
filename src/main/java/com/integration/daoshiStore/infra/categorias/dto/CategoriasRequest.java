package com.integration.daoshiStore.infra.categorias.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriasRequest(@NotBlank String name) {
}

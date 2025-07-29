package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.ProductEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductUpdateRequest(
        @NotBlank String name,
        @NotBlank String imageUrl,
        @NotNull BigDecimal price,
        Integer stock,
        boolean precoVariavel,
        BigDecimal valorUnitario
) {
    public ProductEntity toEntity() {
        ProductEntity entity = new ProductEntity();
        entity.setName(name);
        entity.setImageUrl(imageUrl);
        entity.setPrice(price);
        entity.setStock(stock);
        entity.setPrecoVariavel(precoVariavel);
        entity.setValorUnitario(valorUnitario);
        return entity;
    }
}

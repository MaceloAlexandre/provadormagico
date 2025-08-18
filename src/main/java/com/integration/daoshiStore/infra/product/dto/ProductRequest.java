package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.ProductEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record ProductRequest(
        String name,
        String descricao,
        String imageUrl,
        Integer stock,
        List<String> categorias,
        BigDecimal precoAte10k,
        BigDecimal precoAte20k,
        BigDecimal precoAte30k
) {
    public ProductEntity toEntity() {
        ProductEntity entity = new ProductEntity();
        entity.setName(name);
        entity.setDescricao(descricao);
        entity.setImageUrl(imageUrl);
        entity.setStock(stock);
        return entity;
    }
}


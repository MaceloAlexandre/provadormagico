package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.ProductEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record ProductResponse(
        Long id,
        String name,
        String imageUrl,
        BigDecimal price,
        Integer stock,
        boolean precoVariavel,
        BigDecimal valorUnitario,
        String descricao,
        LocalDateTime createdAt,
        List<String> categorias
) {
    public ProductResponse(ProductEntity entity) {
        this(
                entity.getId(),
                entity.getName(),
                entity.getImageUrl(),
                entity.getPrice(),
                entity.getStock(),
                entity.isPrecoVariavel(),
                entity.getValorUnitario(),
                entity.getDescricao(),
                entity.getCreatedAt(),
                entity.getCategories().stream().map(c -> c.getName()).collect(Collectors.toList())
        );
    }
}


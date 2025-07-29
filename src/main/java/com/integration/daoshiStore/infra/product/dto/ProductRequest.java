package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.ProductEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record ProductRequest(
        @NotBlank String name,
        @NotBlank String imageUrl,
        @NotNull BigDecimal price,
        Integer stock,
        boolean precoVariavel,
        BigDecimal valorUnitario,
        String descricao,
        List<String> categorias // se estiver usando categoria por nome
) {
    public ProductEntity toEntity() {
        ProductEntity entity = new ProductEntity();
        entity.setName(name);
        entity.setImageUrl(imageUrl);
        entity.setPrice(price);
        entity.setStock(stock);
        entity.setPrecoVariavel(precoVariavel);
        entity.setValorUnitario(valorUnitario);
        entity.setDescricao(descricao);
        return entity;
    }
}

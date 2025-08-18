package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.FaixaPreco;
import com.integration.daoshiStore.core.product.ProductEntity;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public record ProductUpdateRequest(
        @NotBlank String name,
        @NotBlank String imageUrl,
        Integer stock,
        BigDecimal precoAte10k,
        BigDecimal precoAte20k,
        BigDecimal precoAte30k
) {
    public ProductEntity toEntity() {
        ProductEntity entity = new ProductEntity();
        entity.setName(name);
        entity.setImageUrl(imageUrl);
        entity.setStock(stock);

        List<FaixaPreco> faixas = new ArrayList<>();
        faixas.add(new FaixaPreco(entity, 1, precoAte10k));
        faixas.add(new FaixaPreco(entity, 10001, precoAte20k));
        faixas.add(new FaixaPreco(entity, 20001, precoAte30k));

        entity.setFaixasPreco(faixas);

        return entity;
    }
}

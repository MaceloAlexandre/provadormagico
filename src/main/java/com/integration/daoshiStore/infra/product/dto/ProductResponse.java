package com.integration.daoshiStore.infra.product.dto;

import com.integration.daoshiStore.core.product.FaixaPreco;
import com.integration.daoshiStore.core.product.ProductEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import java.util.stream.Collectors;

public record ProductResponse(
        Long id,
        String name,
        String descricao,
        String imageUrl,
        Integer stock,
        List<String> categorias,
        BigDecimal precoAte10k,
        BigDecimal precoAte20k,
        BigDecimal precoAte30k,
        boolean precoVariavel,
        List<Map<String, Object>> faixasPreco,
        LocalDateTime createdAt
) {

    public ProductResponse(ProductEntity entity) {
        this(
                entity.getId(),
                entity.getName(),
                entity.getDescricao(),
                entity.getImageUrl(),
                entity.getStock(),
                entity.getCategories().stream()
                        .map(c -> c.getName())
                        .collect(Collectors.toList()),
                findPrecoFaixa(entity, 1),
                findPrecoFaixa(entity, 10001),
                findPrecoFaixa(entity, 20001),
                entity.isPrecoVariavel(),
                convertFaixas(entity),
                entity.getCreatedAt()
        );
    }

    private static BigDecimal findPrecoFaixa(ProductEntity entity, int quantidadeMinima) {
        return entity.getFaixasPreco().stream()
                .filter(faixa -> faixa.getQuantidadeMinima() == quantidadeMinima)
                .findFirst()
                .map(FaixaPreco::getPrecoUnitario)
                .orElse(BigDecimal.ZERO);
    }

    private static List<Map<String, Object>> convertFaixas(ProductEntity entity) {
        return entity.getFaixasPreco().stream()
                .map(faixa -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("quantidadeMinima", faixa.getQuantidadeMinima());
                    map.put("precoUnitario", faixa.getPrecoUnitario());
                    return map;
                })
                .collect(Collectors.toList());
    }
}

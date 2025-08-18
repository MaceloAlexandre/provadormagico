package com.integration.daoshiStore.core.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductGateway {
    ProductEntity save(ProductEntity product);
    Optional<ProductEntity> update(Long id, ProductEntity entity);
    Optional<ProductEntity> findById(Long id);
    List<ProductEntity> findAll();
    List<ProductEntity> findAllByIdIn(List<Long> ids);
    void deleteById(Long id);
    BigDecimal calcularPrecoPorQuantidade(Long id, Integer quantidade);


}

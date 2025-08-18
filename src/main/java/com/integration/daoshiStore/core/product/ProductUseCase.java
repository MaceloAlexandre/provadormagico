package com.integration.daoshiStore.core.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductUseCase {
    ProductEntity createProduct(ProductEntity product);
    Optional<ProductEntity> update(Long id, ProductEntity entity);
    Optional<ProductEntity> getProductById(Long id);
    List<ProductEntity> listAllProducts();
    void deleteProduct(Long id);
    BigDecimal calcularPrecoPorQuantidade(Long id, Integer quantidade);
}

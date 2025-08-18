package com.integration.daoshiStore.infra.product;

import com.integration.daoshiStore.core.product.ProductEntity;
import com.integration.daoshiStore.core.product.ProductGateway;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductGateway productGateway;

    public ProductService(ProductGateway productGateway) {
        this.productGateway = productGateway;
    }

    public List<ProductEntity> findAll() {
        return productGateway.findAll();
    }

    public Optional<ProductEntity> findById(Long id) {
        return productGateway.findById(id);
    }

    public ProductEntity create(ProductEntity product) {
        // aqui pode adicionar regras de negócio, validações, etc
        return productGateway.save(product);
    }

    public Optional<ProductEntity> update(Long Id, ProductEntity product) {
        // pode verificar se o produto existe antes de atualizar, por exemplo
        return productGateway.update(Id, product);
    }

    public void delete(Long id) {
        productGateway.deleteById(id);
    }

    public List<ProductEntity> findAllByIdIn(List<Long> ids) {
        return productGateway.findAllByIdIn(ids);
    }

    public BigDecimal calcularPrecoPorQuantidade(Long id, Integer quantidade){
        return productGateway.calcularPrecoPorQuantidade(id, quantidade);
    }
}

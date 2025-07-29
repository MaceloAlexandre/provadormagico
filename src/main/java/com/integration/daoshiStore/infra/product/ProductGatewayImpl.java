package com.integration.daoshiStore.infra.product;

import com.integration.daoshiStore.core.product.ProductEntity;
import com.integration.daoshiStore.core.product.ProductGateway;
import com.integration.daoshiStore.infra.categorias.CategoriasJpaRepository;
import com.integration.daoshiStore.infra.product.ProductJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductGatewayImpl implements ProductGateway {

    private final ProductJpaRepository repository;
    private final CategoriasJpaRepository categoryRepository;

    public ProductGatewayImpl(ProductJpaRepository repository, CategoriasJpaRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductEntity save(ProductEntity entity) {
        // Se necessário, aqui você pode tratar as categorias ou outras regras antes de salvar
        return repository.save(entity);
    }

    public Optional<ProductEntity> update(Long id, ProductEntity entity) {
        return repository.findById(id).map(existing -> {
            existing.setName(entity.getName());
            existing.setImageUrl(entity.getImageUrl());
            existing.setPrice(entity.getPrice());
            existing.setStock(entity.getStock());
            existing.setPrecoVariavel(entity.isPrecoVariavel());
            existing.setValorUnitario(entity.getValorUnitario());
            return repository.save(existing);
        });
    }

    @Override
    public List<ProductEntity> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<ProductEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<ProductEntity> findAllByIdIn(List<Long> ids){
        return repository.findAllByIdIn(ids);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

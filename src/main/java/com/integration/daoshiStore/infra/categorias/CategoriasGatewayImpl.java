package com.integration.daoshiStore.infra.categorias;

import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import com.integration.daoshiStore.core.categorias.CategoriasGateway;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CategoriasGatewayImpl implements CategoriasGateway {

    private final CategoriasJpaRepository repository;

    public CategoriasGatewayImpl(CategoriasJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public CategoriasEntity save(CategoriasEntity categoria) {
        return repository.save(categoria);
    }

    @Override
    public List<CategoriasEntity> listAll() {
        return repository.findAll();
    }

    @Override
    public Optional<CategoriasEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<CategoriasEntity> findByName(String name){
        return repository.findByName(name);
    }


    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

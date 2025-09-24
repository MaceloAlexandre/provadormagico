package com.integration.votaqui.infra.categorie;

import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.core.categories.CategorieGateway;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CategoriaeGatewayImpl implements CategorieGateway {

    private final CategorieJpaRepository repository;

    public CategoriaeGatewayImpl(CategorieJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public CategorieEntity save(CategorieEntity categoria) {
        return repository.save(categoria);
    }

    @Override
    public List<CategorieEntity> listAll() {
        return repository.findAll();
    }

    @Override
    public Optional<CategorieEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<CategorieEntity> findByName(String name){
        return repository.findByName(name);
    }


    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

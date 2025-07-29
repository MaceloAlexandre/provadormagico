package com.integration.daoshiStore.core.categorias;

import java.util.List;
import java.util.Optional;

public interface CategoriasGateway {
    CategoriasEntity save(CategoriasEntity categoria);
    List<CategoriasEntity> listAll();
    Optional<CategoriasEntity> findById(Long id);
    Optional<CategoriasEntity> findByName(String name);
    void deleteById(Long id);
}

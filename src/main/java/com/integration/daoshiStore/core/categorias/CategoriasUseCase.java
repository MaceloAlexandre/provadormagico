package com.integration.daoshiStore.core.categorias;

import java.util.List;
import java.util.Optional;

public interface CategoriasUseCase {

    CategoriasEntity createCategoria(CategoriasEntity categoria);

    List<CategoriasEntity> listAll();

    Optional<CategoriasEntity> findById(Long id);

    Optional<CategoriasEntity> findByName(String name);

    void deleteCategoria(Long id);
}

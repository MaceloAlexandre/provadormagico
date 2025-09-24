package com.integration.votaqui.core.categories;

import java.util.List;
import java.util.Optional;

public interface CategorieUseCase {

    CategorieEntity createCategoria(CategorieEntity categoria);

    List<CategorieEntity> listAll();

    Optional<CategorieEntity> findById(Long id);

    Optional<CategorieEntity> findByName(String name);

    void deleteCategoria(Long id);
}

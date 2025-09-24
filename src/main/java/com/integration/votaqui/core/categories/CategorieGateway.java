package com.integration.votaqui.core.categories;

import java.util.List;
import java.util.Optional;

public interface CategorieGateway {
    CategorieEntity save(CategorieEntity categoria);
    List<CategorieEntity> listAll();
    Optional<CategorieEntity> findById(Long id);
    Optional<CategorieEntity> findByName(String name);
    void deleteById(Long id);
}

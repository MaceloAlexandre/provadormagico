package com.integration.votaqui.infra.categorie;

import com.integration.votaqui.core.categories.CategorieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategorieJpaRepository extends JpaRepository<CategorieEntity, Long> {
    Optional<CategorieEntity> findByName(String name); // <- Adicione isso aqui!
}
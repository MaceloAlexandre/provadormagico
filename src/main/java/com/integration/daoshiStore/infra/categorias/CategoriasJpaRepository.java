package com.integration.daoshiStore.infra.categorias;

import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriasJpaRepository extends JpaRepository<CategoriasEntity, Long> {
    Optional<CategoriasEntity> findByName(String name); // <- Adicione isso aqui!
}
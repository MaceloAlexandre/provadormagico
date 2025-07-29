package com.integration.daoshiStore.infra.categorias;

import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import com.integration.daoshiStore.core.product.ProductEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CategoriasService {

    private final CategoriasJpaRepository categoriasJpaRepository;

    public CategoriasService(CategoriasJpaRepository categoriasRepository) {
        this.categoriasJpaRepository = categoriasRepository;
    }

    // Buscar categoria pelo ID
    public Optional<CategoriasEntity> findById(Long id) {
        return categoriasJpaRepository.findById(id);
    }

    public Optional<CategoriasEntity> findByName(String name){
        return categoriasJpaRepository.findByName(name);
    }


    // Retornar lista de produtos associados à categoria
    public List<ProductEntity> findProductsByCaterogoria(Long id) {
        Optional<CategoriasEntity> categoriaOpt = categoriasJpaRepository.findById(id);

        if (categoriaOpt.isEmpty()) {
            return List.of();
        }

        Set<ProductEntity> produtosSet = categoriaOpt.get().getProducts();
        return produtosSet.stream().collect(Collectors.toList());
    }

    // Criar nova categoria
    public CategoriasEntity createCategoria(CategoriasEntity categoria) {
        return categoriasJpaRepository.save(categoria);
    }

    // Listar todas as categorias
    public List<CategoriasEntity> listAll() {
        return categoriasJpaRepository.findAll();
    }

    // Atualizar nome da categoria
    public Optional<CategoriasEntity> updateCategoria(Long id, String novoNome) {
        Optional<CategoriasEntity> categoriaOpt = categoriasJpaRepository.findById(id);

        if (categoriaOpt.isEmpty()) {
            return Optional.empty();
        }

        CategoriasEntity categoria = categoriaOpt.get();
        categoria.setName(novoNome);
        return Optional.of(categoriasJpaRepository.save(categoria));
    }

    // Deletar categoria
    public boolean deleteCategoria(Long id) {
        if (!categoriasJpaRepository.existsById(id)) {
            return false;
        }
        categoriasJpaRepository.deleteById(id);
        return true;
    }
}

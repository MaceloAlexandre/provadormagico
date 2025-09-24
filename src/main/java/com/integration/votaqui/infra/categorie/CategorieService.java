package com.integration.votaqui.infra.categorie;

import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.core.voting.VotingEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CategorieService {

    private final CategorieJpaRepository categoriasJpaRepository;

    public CategorieService(CategorieJpaRepository categoriasRepository) {
        this.categoriasJpaRepository = categoriasRepository;
    }

    // Buscar categoria pelo ID
    public Optional<CategorieEntity> findById(Long id) {
        return categoriasJpaRepository.findById(id);
    }

    // Buscar categoria pelo nome
    public Optional<CategorieEntity> findByName(String name){
        return categoriasJpaRepository.findByName(name);
    }

    // Retornar lista de votings associados à categoria
    public List<VotingEntity> findVotingsByCategoria(Long id) {
        Optional<CategorieEntity> categoriaOpt = categoriasJpaRepository.findById(id);

        if (categoriaOpt.isEmpty()) {
            return List.of();
        }

        Set<VotingEntity> votingsSet = categoriaOpt.get().getVotings();
        return votingsSet.stream().collect(Collectors.toList());
    }

    // Criar nova categoria
    public CategorieEntity createCategoria(CategorieEntity categoria) {
        return categoriasJpaRepository.save(categoria);
    }

    // Listar todas as categorias
    public List<CategorieEntity> listAll() {
        return categoriasJpaRepository.findAll();
    }

    // Atualizar nome da categoria
    public Optional<CategorieEntity> updateCategoria(Long id, String novoNome) {
        Optional<CategorieEntity> categoriaOpt = categoriasJpaRepository.findById(id);

        if (categoriaOpt.isEmpty()) {
            return Optional.empty();
        }

        CategorieEntity categoria = categoriaOpt.get();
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

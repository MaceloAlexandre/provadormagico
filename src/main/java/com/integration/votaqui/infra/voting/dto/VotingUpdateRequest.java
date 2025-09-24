package com.integration.votaqui.infra.voting.dto;

import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Set;

/**
 * DTO para atualização de uma votação existente.
 */
public record VotingUpdateRequest(
        @NotBlank String name,
        String descricao,
        @NotBlank String imageUrl,
        List<String> categorias, // nomes das categorias (controller/gateway resolve)
        List<OptionRequest> options // opções com nome + imagem
) {

    /**
     * Converte os dados principais do request em uma entidade de votação.
     * As categorias e opções devem ser tratadas separadamente,
     * pois dependem de consultas a outros gateways/repos.
     */
    public VotingEntity toEntity() {
        VotingEntity entity = new VotingEntity();
        entity.setName(name);
        entity.setDescricao(descricao);
        entity.setImageUrl(imageUrl);
        return entity;
    }

    /**
     * Adiciona ou substitui as opções na entidade de votação.
     * Evita duplicação de opções.
     * @param entity VotingEntity
     */
    public void setOptionsToEntity(VotingEntity entity) {
        if (options != null && !options.isEmpty()) {
            List<VotingOptionEntity> optionEntities = options.stream()
                    .map(opt -> new VotingOptionEntity(
                            opt.name(),
                            entity,
                            opt.imageUrl() // imagem opcional
                    ))
                    .toList();
            entity.setOptions(optionEntities);
        }
    }

    /**
     * Associa categorias já resolvidas (do gateway) à entidade de votação.
     * @param entity VotingEntity
     * @param categoryEntities Set<CategorieEntity>
     */
    public void addCategoriesToEntity(VotingEntity entity, Set<CategorieEntity> categoryEntities) {
        if (categoryEntities != null && !categoryEntities.isEmpty()) {
            entity.setCategories(categoryEntities);
        }
    }

    /**
     * Classe interna para representar cada opção de votação
     * com nome e imagem.
     */
    public static record OptionRequest(String name, String imageUrl) {}
}

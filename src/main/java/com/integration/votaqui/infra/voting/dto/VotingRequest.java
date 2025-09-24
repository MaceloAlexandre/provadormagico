package com.integration.votaqui.infra.voting.dto;

import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO para criar uma votação.
 * Cada opção pode ter nome + imagem (imagem opcional).
 */
public record VotingRequest(
        String name,
        String descricao,
        String imageUrl,
        List<OptionRequest> options, // cada opção tem nome + imagem
        List<String> categorias,
        LocalDateTime deadline,
        Boolean publica,
        Integer voteLimit
) {

    /**
     * Converte o DTO em uma entidade VotingEntity.
     * As opções já são convertidas aqui, evitando duplicação.
     */
    public VotingEntity toEntity() {
        VotingEntity entity = new VotingEntity();
        entity.setName(name);
        entity.setDescricao(descricao);
        entity.setImageUrl(imageUrl);
        entity.setDeadline(deadline);
        entity.setPublica(publica != null ? publica : false);
        entity.setVoteLimit(voteLimit);

        // Converter opções em VotingOptionEntity
        if (options != null) {
            List<VotingOptionEntity> optionEntities = options.stream()
                    .map(opt -> new VotingOptionEntity(
                            opt.name(),
                            entity,
                            opt.imageUrl() // imagem opcional
                    ))
                    .collect(Collectors.toList());

            entity.setOptions(optionEntities);
        }

        return entity;
    }

    /**
     * Classe interna para representar cada opção de votação
     * com nome e imagem.
     */
    public static record OptionRequest(String name, String imageUrl) {}
}

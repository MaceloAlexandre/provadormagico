package com.integration.votaqui.infra.voting.dto;

import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record VotingResponse(
        Long id,
        String name,
        String descricao,
        String imageUrl,
        List<String> categorias,
        List<OptionResponse> options,
        LocalDateTime createdAt,
        LocalDateTime deadline,
        boolean publica,
        Integer voteLimit
) {
    public VotingResponse(VotingEntity entity) {
        this(
                entity.getId(),
                entity.getName(),
                entity.getDescricao(),
                entity.getImageUrl(),
                entity.getCategories().stream()
                        .map(CategorieEntity::getName)
                        .collect(Collectors.toList()),
                entity.getOptions().stream()
                        .map(option -> new OptionResponse(option.getName(), option.getImageUrl()))
                        .collect(Collectors.toList()),
                entity.getCreatedAt(),
                entity.getDeadline(),
                entity.isPublica(),
                entity.getVoteLimit()
        );
    }
}

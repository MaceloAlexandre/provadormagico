package com.integration.votaqui.core.voting;

import java.util.List;
import java.util.Optional;

public interface VotingGateway {

    // Salva uma nova votação
    VotingEntity save(VotingEntity voting);

    // Atualiza uma votação existente
    Optional<VotingEntity> update(Long id, VotingEntity entity);

    // Busca uma votação pelo ID
    Optional<VotingEntity> findById(Long id);

    // Busca todas as votações
    List<VotingEntity> findAll();

    // Busca várias votações por lista de IDs
    List<VotingEntity> findAllByIdIn(List<Long> ids);

    // Remove uma votação pelo ID
    void deleteById(Long id);

    // Incrementa um voto em uma opção específica
    Optional<VotingOptionEntity> voteOption(Long votingId, Long optionId);

    List<VotingEntity> findByNameContainingIgnoreCase(String name);
}

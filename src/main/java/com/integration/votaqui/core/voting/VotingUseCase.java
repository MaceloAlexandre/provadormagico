package com.integration.votaqui.core.voting;

import java.util.List;
import java.util.Optional;

public interface VotingUseCase {

    // Cria uma nova votação
    VotingEntity createVoting(VotingEntity voting);

    // Atualiza uma votação existente
    Optional<VotingEntity> updateVoting(Long id, VotingEntity voting);

    // Busca uma votação pelo ID
    Optional<VotingEntity> getVotingById(Long id);

    // Lista todas as votações
    List<VotingEntity> listAllVotings();

    // Deleta uma votação pelo ID
    void deleteVoting(Long id);

    // Registra um voto em uma opção específica
    Optional<VotingOptionEntity> voteOption(Long votingId, Long optionId);
}

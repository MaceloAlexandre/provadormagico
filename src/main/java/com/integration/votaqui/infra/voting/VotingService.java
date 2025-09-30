package com.integration.votaqui.infra.voting;

import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;
import com.integration.votaqui.core.voting.VotingGateway;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VotingService {

    private final VotingGateway votingGateway;

    public VotingService(VotingGateway votingGateway) {
        this.votingGateway = votingGateway;
    }

    public List<VotingEntity> findAll() {
        return votingGateway.findAll();
    }

    public Optional<VotingEntity> findById(Long id) {
        return votingGateway.findById(id);
    }

    public VotingEntity create(VotingEntity voting) {
        // Regras de negócio ou validações podem ser adicionadas aqui
        return votingGateway.save(voting);
    }

    public Optional<VotingEntity> update(Long id, VotingEntity voting) {
        return votingGateway.update(id, voting);
    }

    public void delete(Long id) {
        votingGateway.deleteById(id);
    }

    public List<VotingEntity> findAllByIdIn(List<Long> ids) {
        return votingGateway.findAllByIdIn(ids);
    }

    // Método para votar em uma opção de uma votação
    public Optional<VotingOptionEntity> voteOption(Long votingId, Long optionId) {
        return votingGateway.voteOption(votingId, optionId);
    }

    public List<VotingEntity> findByNameContainingIgnoreCase(String name) {
        return votingGateway.findByNameContainingIgnoreCase(name);
    }
}

package com.integration.votaqui.infra.voting;

import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;
import com.integration.votaqui.core.voting.VotingGateway;
import com.integration.votaqui.infra.categorie.CategorieJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class VotingGatewayImpl implements VotingGateway {

    private final VotingJpaRepository repository;
    private final CategorieJpaRepository categoryRepository;

    public VotingGatewayImpl(VotingJpaRepository repository, CategorieJpaRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public VotingEntity save(VotingEntity entity) {
        // Se necessário, tratar categorias ou outras regras antes de salvar
        return repository.save(entity);
    }

    @Override
    public Optional<VotingEntity> update(Long id, VotingEntity entity) {
        return repository.findById(id).map(existing -> {
            existing.setName(entity.getName());
            existing.setImageUrl(entity.getImageUrl());
            existing.setDescricao(entity.getDescricao());
            existing.setCategories(entity.getCategories());

            // Atualiza opções de votação
            existing.getOptions().clear();
            for (VotingOptionEntity option : entity.getOptions()) {
                VotingOptionEntity newOption = new VotingOptionEntity(option.getName(), existing);
                existing.getOptions().add(newOption);
            }

            return repository.save(existing);
        });
    }

    @Override
    public List<VotingEntity> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<VotingEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<VotingEntity> findAllByIdIn(List<Long> ids){
        return repository.findAllByIdIn(ids);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<VotingOptionEntity> voteOption(Long votingId, Long optionId) {
        Optional<VotingEntity> votingOpt = repository.findById(votingId);
        if (votingOpt.isEmpty()) return Optional.empty();

        VotingEntity voting = votingOpt.get();
        Optional<VotingOptionEntity> optionOpt = voting.getOptions().stream()
                .filter(o -> o.getId().equals(optionId))
                .findFirst();

        optionOpt.ifPresent(VotingOptionEntity::addVote); // incrementa voto
        optionOpt.ifPresent(o -> repository.save(voting)); // salva alteração
        return optionOpt;
    }

    public List<VotingEntity> findByNameContainingIgnoreCase(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

}

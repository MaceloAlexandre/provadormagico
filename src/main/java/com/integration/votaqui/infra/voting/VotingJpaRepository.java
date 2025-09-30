package com.integration.votaqui.infra.voting;

import com.integration.votaqui.core.voting.VotingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VotingJpaRepository extends JpaRepository<VotingEntity, Long> {
    List<VotingEntity> findByNameContainingIgnoreCase(String name);
    List<VotingEntity> findAllByIdIn(List<Long> ids);
}

package com.integration.votaqui.infra.voting.dto;

import com.integration.votaqui.core.voting.VotingOptionEntity;

public record VotingOptionResponse(Long id, String name, Integer votes, String imageUrl) {
    public VotingOptionResponse(VotingOptionEntity entity) {
        this(entity.getId(), entity.getName(), entity.getVotes(), entity.getImageUrl());
    }
}
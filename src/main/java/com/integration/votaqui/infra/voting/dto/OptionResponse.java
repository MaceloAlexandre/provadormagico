package com.integration.votaqui.infra.voting.dto;

import com.integration.votaqui.core.voting.VotingOptionEntity;

public record OptionResponse(
        String name,
        String imageUrl,
        Integer votes
) {
    public OptionResponse(VotingOptionEntity entity) {
        this(entity.getName(), entity.getImageUrl(), entity.getVotes());
    }
}
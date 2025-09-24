package com.integration.votaqui.core.voting;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "voting_options")
public class VotingOptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da opção é obrigatório")
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer votes = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voting_id")
    private VotingEntity voting;

    // Novo campo opcional
    @Column(name = "image_url")
    private String imageUrl;

    public VotingOptionEntity() {}

    public VotingOptionEntity(String name, VotingEntity voting) {
        this.name = name;
        this.voting = voting;
    }

    public VotingOptionEntity(String name, VotingEntity voting, String imageUrl) {
        this.name = name;
        this.voting = voting;
        this.imageUrl = imageUrl;
    }

    // Getters e setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getVotes() { return votes; }
    public void setVotes(Integer votes) { this.votes = votes; }

    public VotingEntity getVoting() { return voting; }
    public void setVoting(VotingEntity voting) { this.voting = voting; }

    public void addVote() { this.votes++; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}

package com.integration.votaqui.core.categories;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.integration.votaqui.core.voting.VotingEntity;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "categories")
public class CategorieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // Mapeamento bidirecional com votings
    @ManyToMany(mappedBy = "categories")
    @JsonBackReference
    private Set<VotingEntity> votings = new HashSet<>();

    public CategorieEntity() {}

    public CategorieEntity(String name) {
        this.name = name;
    }

    // Getters e setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<VotingEntity> getVotings() {
        return votings;
    }

    public void setVotings(Set<VotingEntity> votings) {
        this.votings = votings;
    }

    // Método auxiliar para adicionar um Voting de forma bidirecional
    public void addVoting(VotingEntity voting) {
        votings.add(voting);
        voting.getCategories().add(this);
    }

    // Método auxiliar para remover um Voting de forma bidirecional
    public void removeVoting(VotingEntity voting) {
        votings.remove(voting);
        voting.getCategories().remove(this);
    }
}


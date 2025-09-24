package com.integration.votaqui.core.voting;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.integration.votaqui.core.categories.CategorieEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "votings")
public class VotingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false)
    private String name;

    @Column(name = "descricao")
    private String descricao;

    @NotBlank(message = "Imagem URL é obrigatória")
    @Column(name = "image_url", nullable = false)
    private String imageUrl;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "voting_category",
            joinColumns = @JoinColumn(name = "voting_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    @JsonManagedReference
    private Set<CategorieEntity> categories = new HashSet<>();

    @OneToMany(mappedBy = "voting", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VotingOptionEntity> options = new ArrayList<>();

    // Novos campos
    @Column(name = "deadline")
    private LocalDateTime deadline;

    @Column(name = "publica", nullable = false)
    private boolean publica = false;

    @Column(name = "vote_limit")
    private Integer voteLimit; // null = sem limite

    // Construtores
    public VotingEntity() {}

    public VotingEntity(String name, String imageUrl) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.createdAt = LocalDateTime.now();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Set<CategorieEntity> getCategories() { return categories; }
    public void setCategories(Set<CategorieEntity> categories) { this.categories = categories; }
    public List<VotingOptionEntity> getOptions() { return options; }
    public void setOptions(List<VotingOptionEntity> options) { this.options = options != null ? options : new ArrayList<>(); }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }

    public boolean isPublica() { return publica; }
    public void setPublica(boolean publica) { this.publica = publica; }

    public Integer getVoteLimit() { return voteLimit; }
    public void setVoteLimit(Integer voteLimit) { this.voteLimit = voteLimit; }

    public void addOption(String optionName, String imageUrl) {
        if(optionName != null && !optionName.isBlank()) {
            VotingOptionEntity option = new VotingOptionEntity(optionName, this);
            option.setImageUrl(imageUrl); // imagem pode ser null
            this.options.add(option);
        }
    }
}

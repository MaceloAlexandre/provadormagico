package com.integration.votaqui.infra.voting;

import com.integration.votaqui.core.categories.CategorieGateway;
import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.core.voting.VotingEntity;
import com.integration.votaqui.core.voting.VotingOptionEntity;
import com.integration.votaqui.infra.voting.dto.VotingOptionResponse;
import com.integration.votaqui.infra.voting.dto.VotingRequest;
import com.integration.votaqui.infra.voting.dto.VotingResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/votings")
public class VotingController {

    private final VotingService votingService;
    private final CategorieGateway categoriasGateway;

    public VotingController(VotingService votingService, CategorieGateway categoriasGateway) {
        this.votingService = votingService;
        this.categoriasGateway = categoriasGateway;
    }

    @Operation(summary = "Cadastrar uma nova votação")
    @PostMapping
    public ResponseEntity<VotingResponse> create(@RequestBody @Valid VotingRequest request) {
        VotingEntity entity = request.toEntity();

// Categorias
        if (request.categorias() != null && !request.categorias().isEmpty()) {
            Set<CategorieEntity> categorias = request.categorias().stream()
                    .filter(nome -> nome != null && !nome.isBlank())
                    .map(nome -> categoriasGateway.findByName(nome)
                            .orElseThrow(() -> new RuntimeException("Categoria não encontrada: " + nome)))
                    .collect(Collectors.toSet());
            entity.setCategories(categorias);
        }

        VotingEntity saved = votingService.create(entity);
        return ResponseEntity.ok(new VotingResponse(saved));
    }

    @Operation(summary = "Atualizar uma votação existente")
    @PutMapping("/{id}")
    public ResponseEntity<VotingResponse> update(@PathVariable Long id, @RequestBody @Valid VotingRequest request) {
        VotingEntity entity = request.toEntity();

        // Categorias
        if (request.categorias() != null && !request.categorias().isEmpty()) {
            Set<CategorieEntity> categorias = request.categorias().stream()
                    .filter(nome -> nome != null && !nome.isBlank())
                    .map(nome -> categoriasGateway.findByName(nome)
                            .orElseThrow(() -> new RuntimeException("Categoria não encontrada: " + nome)))
                    .collect(Collectors.toSet());
            entity.setCategories(categorias);
        }

        // Opções com imagem (substitui todas as opções de uma vez)
        if (request.options() != null && !request.options().isEmpty()) {
            List<VotingOptionEntity> optionEntities = request.options().stream()
                    .map(opt -> new VotingOptionEntity(
                            opt.name(),
                            entity,
                            opt.imageUrl()
                    ))
                    .toList();
            entity.setOptions(optionEntities);
        } else {
            // se não houver opções, limpa a lista
            entity.setOptions(new ArrayList<>());
        }

        return votingService.update(id, entity)
                .map(VotingResponse::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Listar todas as votações ou buscar por nome")
    @GetMapping
    public ResponseEntity<List<VotingResponse>> listAll(@RequestParam(required = false) String search) {
        List<VotingEntity> votings;

        if (search != null && !search.isBlank()) {
            votings = votingService.findByNameContainingIgnoreCase(search);
        } else {
            votings = votingService.findAll();
        }

        List<VotingResponse> response = votings.stream()
                .map(VotingResponse::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Buscar votação por ID")
    @GetMapping("/{id}")
    public ResponseEntity<VotingResponse> findById(@PathVariable Long id) {
        return votingService.findById(id)
                .map(VotingResponse::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Excluir votação por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        votingService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Votar em uma opção de uma votação")
    @PostMapping("/{votingId}/vote/{optionId}")
    public ResponseEntity<VotingOptionResponse> voteOption(
            @PathVariable Long votingId,
            @PathVariable Long optionId) {

        Optional<VotingOptionEntity> option = votingService.voteOption(votingId, optionId);
        return option.map(o -> ResponseEntity.ok(new VotingOptionResponse(o)))
                .orElse(ResponseEntity.notFound().build());
    }
}

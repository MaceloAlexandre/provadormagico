package com.integration.votaqui.infra.categorie;

import com.integration.votaqui.core.categories.CategorieEntity;
import com.integration.votaqui.infra.categorie.dto.CategoriasRequest;
import com.integration.votaqui.infra.categorie.dto.CategoriasResponse;
import com.integration.votaqui.infra.voting.dto.VotingResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categorias")
public class CategorieController {

    private final CategorieService useCase;

    public CategorieController(CategorieService useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public ResponseEntity<List<CategoriasResponse>> listAll() {
        List<CategoriasResponse> categorias = useCase.listAll()
                .stream()
                .map(cat -> new CategoriasResponse(cat.getId(), cat.getName()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriasResponse> findById(@PathVariable Long id) {
        Optional<CategorieEntity> categoriaOpt = useCase.findById(id);
        return categoriaOpt
                .map(cat -> ResponseEntity.ok(new CategoriasResponse(cat.getId(), cat.getName())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoriasResponse> create(@RequestBody @Valid CategoriasRequest request) {
        CategorieEntity categoria = new CategorieEntity();
        categoria.setName(request.name());

        CategorieEntity saved = useCase.createCategoria(categoria);

        return ResponseEntity.status(201).body(new CategoriasResponse(saved.getId(), saved.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.deleteCategoria(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/votings")
    public ResponseEntity<List<VotingResponse>> findVotingsByCategoriaId(@PathVariable Long id) {
        Optional<CategorieEntity> categoriaOpt = useCase.findById(id);
        if (categoriaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<VotingResponse> votings = categoriaOpt.get().getVotings()
                .stream()
                .map(VotingResponse::new) // converte para DTO
                .collect(Collectors.toList());

        return ResponseEntity.ok(votings);
    }
}

package com.integration.daoshiStore.infra.categorias;

import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import com.integration.daoshiStore.core.product.ProductEntity;
import com.integration.daoshiStore.infra.categorias.dto.CategoriasRequest;
import com.integration.daoshiStore.infra.categorias.dto.CategoriasResponse;
import com.integration.daoshiStore.infra.product.dto.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categorias")
public class CategoriasController {

    private final CategoriasService useCase;

    public CategoriasController(CategoriasService useCase) {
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
        Optional<CategoriasEntity> categoriaOpt = useCase.findById(id);
        return categoriaOpt
                .map(cat -> ResponseEntity.ok(new CategoriasResponse(cat.getId(), cat.getName())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoriasResponse> create(@RequestBody @Valid CategoriasRequest request) {
        CategoriasEntity categoria = new CategoriasEntity();
        categoria.setName(request.name());

        CategoriasEntity saved = useCase.createCategoria(categoria);

        return ResponseEntity.status(201).body(new CategoriasResponse(saved.getId(), saved.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.deleteCategoria(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/produtos")
    public ResponseEntity<List<ProductResponse>> findProductsByCategoriaId(@PathVariable Long id) {
        Optional<CategoriasEntity> categoriaOpt = useCase.findById(id);
        if (categoriaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<ProductResponse> produtos = categoriaOpt.get().getProducts()
                .stream()
                .map(ProductResponse::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(produtos);
    }
}

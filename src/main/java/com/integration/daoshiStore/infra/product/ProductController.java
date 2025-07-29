package com.integration.daoshiStore.infra.product;

import com.integration.daoshiStore.core.categorias.CategoriasGateway;
import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import com.integration.daoshiStore.core.product.ProductEntity;
import com.integration.daoshiStore.core.product.ProductUseCase;
import com.integration.daoshiStore.infra.product.dto.ProductRequest;
import com.integration.daoshiStore.infra.product.dto.ProductResponse;
import com.integration.daoshiStore.infra.product.dto.ProductUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/produtos")
public class ProductController {

    private final ProductService useCase;
    private final CategoriasGateway categoriasGateway;

    public ProductController(ProductService useCase, CategoriasGateway categoriasGateway) {
        this.useCase = useCase;
        this.categoriasGateway = categoriasGateway;
    }

    @Operation(summary = "Cadastrar um novo produto")
    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductRequest request) {
        ProductEntity entity = request.toEntity();

        if (request.categorias() != null && !request.categorias().isEmpty()) {
            Set<CategoriasEntity> categorias = request.categorias().stream()
                    .map(nome -> categoriasGateway.findByName(nome)
                            .orElseThrow(() -> new RuntimeException("Categoria não encontrada: " + nome)))
                    .collect(Collectors.toSet());

            entity.setCategories(categorias);
        }

        ProductEntity saved = useCase.create(entity);
        return ResponseEntity.ok(new ProductResponse(saved));
    }

    @Operation(summary = "Atualizar produto existente")
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id, @RequestBody @Valid ProductUpdateRequest request) {
        return useCase.update(id, request.toEntity())
                .map(updated -> ResponseEntity.ok(new ProductResponse(updated)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Listar todos os produtos")
    @GetMapping
    public ResponseEntity<List<ProductResponse>> listAll() {
        List<ProductResponse> list = useCase.findAll()
                .stream()
                .map(ProductResponse::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Buscar produto por ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        return useCase.findById(id)
                .map(product -> ResponseEntity.ok(new ProductResponse(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Buscar múltiplos produtos por ID")
    @GetMapping("/destaques")
    public ResponseEntity<List<ProductResponse>> findByIds(@RequestParam List<Long> ids) {
        List<ProductEntity> produtos = useCase.findAllByIdIn(ids); // método no useCase
        List<ProductResponse> response = produtos.stream()
                .map(ProductResponse::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Excluir produto por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}

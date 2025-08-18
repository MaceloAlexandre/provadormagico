package com.integration.daoshiStore.infra.product;

import com.integration.daoshiStore.core.product.FaixaPreco;
import com.integration.daoshiStore.core.product.ProductEntity;
import com.integration.daoshiStore.core.product.ProductGateway;
import com.integration.daoshiStore.infra.categorias.CategoriasJpaRepository;
import com.integration.daoshiStore.infra.product.ProductJpaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class ProductGatewayImpl implements ProductGateway {

    private final ProductJpaRepository repository;
    private final CategoriasJpaRepository categoryRepository;

    public ProductGatewayImpl(ProductJpaRepository repository, CategoriasJpaRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductEntity save(ProductEntity entity) {
        // Se necessário, aqui você pode tratar as categorias ou outras regras antes de salvar
        return repository.save(entity);
    }

    @Override
    public Optional<ProductEntity> update(Long id, ProductEntity entity) {
        return repository.findById(id).map(existing -> {
            existing.setName(entity.getName());
            existing.setImageUrl(entity.getImageUrl());
            existing.setStock(entity.getStock());

            // Atualiza as faixas de preço:
            existing.getFaixasPreco().clear();

            // Copia faixas de preço do entity passado para o existente,
            // mantendo a referência ao 'existing' como produto pai
            List<FaixaPreco> novasFaixas = new ArrayList<>();
            for (FaixaPreco faixa : entity.getFaixasPreco()) {
                FaixaPreco novaFaixa = new FaixaPreco(existing, faixa.getQuantidadeMinima(), faixa.getPrecoUnitario());
                novasFaixas.add(novaFaixa);
            }
            existing.setFaixasPreco(novasFaixas);

            return repository.save(existing);
        });
    }

    @Override
    public List<ProductEntity> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<ProductEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<ProductEntity> findAllByIdIn(List<Long> ids){
        return repository.findAllByIdIn(ids);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public BigDecimal calcularPrecoPorQuantidade(Long id, Integer quantidade) {
        Optional<ProductEntity> produtoOpt = repository.findById(id);
        if (produtoOpt.isEmpty()) return null;

        ProductEntity produto = produtoOpt.get();

        return produto.getFaixaParaQuantidade(quantidade)
                .map(FaixaPreco::getPrecoUnitario)
                .orElse(null); // ou um valor padrão como BigDecimal.ZERO
    }


}

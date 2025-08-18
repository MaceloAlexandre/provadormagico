package com.integration.daoshiStore.core.product;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "faixas_preco")
public class FaixaPreco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProductEntity produto;

    @NotNull
    @Column(name = "quantidade_minima", nullable = false)
    private Integer quantidadeMinima;

    @NotNull
    @Column(name = "preco_unitario", precision = 10, scale = 4, nullable = false)
    private BigDecimal precoUnitario;

    public FaixaPreco(){
    };

    public FaixaPreco(ProductEntity produto, Integer quantidadeMinima, BigDecimal precoUnitario) {
        this.produto = produto;
        this.quantidadeMinima = quantidadeMinima;
        this.precoUnitario = precoUnitario;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public ProductEntity getProduto() {
        return produto;
    }

    public void setProduto(ProductEntity produto) {
        this.produto = produto;
    }

    public Integer getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(Integer quantidadeMinima) {
        this.quantidadeMinima = quantidadeMinima;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}

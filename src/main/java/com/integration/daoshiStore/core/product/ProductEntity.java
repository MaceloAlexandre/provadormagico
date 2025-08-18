package com.integration.daoshiStore.core.product;

import com.integration.daoshiStore.core.categorias.CategoriasEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "produtos")
public class ProductEntity {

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

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "product_category",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<CategoriasEntity> categories = new HashSet<>();

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FaixaPreco> faixasPreco = new ArrayList<>();

    // Construtores
    public ProductEntity() {}

    public ProductEntity(String name, String imageUrl) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.createdAt = LocalDateTime.now();
    }

    public void adicionarFaixasPadrao(BigDecimal preco10k, BigDecimal preco20k, BigDecimal preco30k) {
        FaixaPreco faixa1 = new FaixaPreco(this, 1, preco10k);       // de 1 até 10.000
        FaixaPreco faixa2 = new FaixaPreco(this, 10001, preco20k);   // de 10.001 até 20.000
        FaixaPreco faixa3 = new FaixaPreco(this, 20001, preco30k);   // acima de 20.001

        faixasPreco.add(faixa1);
        faixasPreco.add(faixa2);
        faixasPreco.add(faixa3);
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Set<CategoriasEntity> getCategories() {
        return categories;
    }

    public void setCategories(Set<CategoriasEntity> categories) {
        this.categories = categories;
    }

    public List<FaixaPreco> getFaixasPreco() {
        return faixasPreco;
    }

    public void setFaixasPreco(List<FaixaPreco> faixasPreco) {
        this.faixasPreco = faixasPreco;
    }

    // Lógica para saber se tem preço variável
    public boolean isPrecoVariavel() {
        return faixasPreco.size() > 1;
    }

    // Busca o valor unitário correto com base na quantidade
    public Optional<FaixaPreco> getFaixaParaQuantidade(int quantidade) {
        return faixasPreco.stream()
                .filter(f -> quantidade >= f.getQuantidadeMinima())
                .max(Comparator.comparingInt(FaixaPreco::getQuantidadeMinima));
    }


}

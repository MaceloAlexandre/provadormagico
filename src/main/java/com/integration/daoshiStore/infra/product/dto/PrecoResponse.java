package com.integration.daoshiStore.infra.product.dto;

import java.math.BigDecimal;

public class PrecoResponse {
    private BigDecimal precoUnitario;

    public PrecoResponse(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}

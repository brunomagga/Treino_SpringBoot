package com.br.brunodev.spring_boot_essentials.dto;

import java.math.BigDecimal;

public class ProdutoDto {
    public String getName() {
        return name;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    private String name;
    private BigDecimal preco;
    private Integer quantidade;
}

package com.spindola.framewise.model.enums;

public enum StatusPedido {
    ORCAMENTO("ORÇAMENTO"),
    PEDIDO("PEDIDO"),
    CANCELADO("CANCELADO");

    private String descricao;

    StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

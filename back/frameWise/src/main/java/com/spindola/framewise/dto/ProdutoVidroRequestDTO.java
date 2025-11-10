package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoVidroRequestDTO(
    String nome,
    BigDecimal valor
) {
}

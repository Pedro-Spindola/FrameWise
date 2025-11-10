package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoVidroResponseDTO(
    Long id,
    String nome,
    BigDecimal valor
) {
}
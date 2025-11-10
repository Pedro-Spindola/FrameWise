package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoPuxadorResponseDTO(
    Long id,
    String nome,
    BigDecimal valor
) {
}
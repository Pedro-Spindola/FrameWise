package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoPuxadorRequestDTO(
    String nome,
    BigDecimal valor
) {
}

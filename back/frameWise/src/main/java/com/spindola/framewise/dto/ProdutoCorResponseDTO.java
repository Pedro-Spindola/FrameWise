package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoCorResponseDTO(
    Long id,
    String nome,
    BigDecimal valor
) {}

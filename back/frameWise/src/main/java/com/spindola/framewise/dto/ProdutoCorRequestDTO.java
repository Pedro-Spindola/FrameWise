package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoCorRequestDTO(
    String nome,
    BigDecimal valor
) {}

package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoPerfilResponseDTO(
    Long id,
    String nome,
    BigDecimal valor
) {}

package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ProdutoPerfilRequestDTO(
    String nome,
    BigDecimal valor
) {}

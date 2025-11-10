package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ServicoAdicionalResponseDTO(
    Long id,
    String nome,
    BigDecimal valor
) {}

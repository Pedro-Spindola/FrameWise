package com.spindola.framewise.dto;

import java.math.BigDecimal;

public record ConfiguracaoResponseDTO(
    Long id,
    BigDecimal margemLucroPercentual,
    BigDecimal impostoPercentual,
    BigDecimal comissaoVendedorPercentual,
    InstituicaoDTO dadosDaEmpresa
) {}

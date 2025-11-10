package com.spindola.framewise.dto;

import java.math.BigDecimal;
import java.util.List;

public record ItemRequestDTO(
    String descricao,
    BigDecimal largura,
    BigDecimal altura,
    int furos,
    String lado,
    Long perfilId,
    Long corId,
    Long vidroId,
    Long puxadorId,
    List<Long> servicoIds
) {}

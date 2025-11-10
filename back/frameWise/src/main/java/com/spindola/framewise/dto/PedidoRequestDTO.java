package com.spindola.framewise.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record PedidoRequestDTO(
    BigDecimal valor,
    LocalDate data,
    String status,
    InstituicaoDTO instituicao,
    Long clienteId,
    Long funcionarioId,
    List<ItemRequestDTO> itens
) {}

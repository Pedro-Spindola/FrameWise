package com.spindola.framewise.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record PedidoResponseDTO(
    Long id,
    BigDecimal valor,
    LocalDate data,
    String status,
    InstituicaoDTO instituicao,
    ClienteResponseDTO cliente, // Enviamos o DTO completo
    FuncionarioResponseDTO funcionario, // Enviamos o DTO completo
    List<ItemResponseDTO> itens
) {}

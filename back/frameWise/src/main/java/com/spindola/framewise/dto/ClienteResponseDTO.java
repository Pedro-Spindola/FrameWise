package com.spindola.framewise.dto;

public record ClienteResponseDTO(
    Long id,
    String nome,
    String telefone,
    String email,
    String documento
) {}

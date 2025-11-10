package com.spindola.framewise.dto;

public record FuncionarioResponseDTO(
    Long id,
    String nome,
    String telefone,
    String email,
    String documento
) {}

package com.spindola.framewise.dto;

public record ClienteRequestDTO(
    String nome,
    String telefone,
    String email,
    String documento
) {
}
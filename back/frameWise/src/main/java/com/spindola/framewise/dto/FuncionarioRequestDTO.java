package com.spindola.framewise.dto;

public record FuncionarioRequestDTO(
    String nome,
    String telefone,
    String email,
    String documento,
    String senha
) {}

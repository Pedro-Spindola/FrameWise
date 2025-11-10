package com.spindola.framewise.dto;

import java.math.BigDecimal;
import java.util.List;

public record ItemResponseDTO(
    Long id,
    String descricao,
    BigDecimal largura,
    BigDecimal altura,
    int furos,
    String lado,
    ProdutoPerfilResponseDTO perfil,
    ProdutoCorResponseDTO cor,
    ProdutoVidroResponseDTO vidro,
    ProdutoPuxadorResponseDTO puxador,
    List<ServicoAdicionalResponseDTO> servicos
) {}

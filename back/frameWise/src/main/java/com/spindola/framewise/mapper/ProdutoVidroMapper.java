package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ProdutoVidroRequestDTO;
import com.spindola.framewise.dto.ProdutoVidroResponseDTO;
import com.spindola.framewise.model.ProdutoVidro;

@Component
public class ProdutoVidroMapper {
    public ProdutoVidro toEntity(ProdutoVidroRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ProdutoVidro(
                null,
                dto.nome(),
                dto.valor()
        );
    }

    public ProdutoVidroResponseDTO toResponseDTO(ProdutoVidro entity) {
        if (entity == null) {
            return null;
        }
        return new ProdutoVidroResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getValor()
        );
    }
}

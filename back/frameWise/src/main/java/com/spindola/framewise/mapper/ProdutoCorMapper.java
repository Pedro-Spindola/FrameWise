package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ProdutoCorRequestDTO;
import com.spindola.framewise.dto.ProdutoCorResponseDTO;
import com.spindola.framewise.model.ProdutoCor;

@Component
public class ProdutoCorMapper {
    public ProdutoCor toEntity(ProdutoCorRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ProdutoCor(
                null,
                dto.nome(),
                dto.valor()
        );
    }

    public ProdutoCorResponseDTO toResponseDTO(ProdutoCor entity) {
        if (entity == null) {
            return null;
        }
        return new ProdutoCorResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getValor()
        );
    }
}

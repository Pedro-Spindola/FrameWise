package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ProdutoPuxadorRequestDTO;
import com.spindola.framewise.dto.ProdutoPuxadorResponseDTO;
import com.spindola.framewise.model.ProdutoPuxador;

@Component
public class ProdutoPuxadorMapper {
    public ProdutoPuxador toEntity(ProdutoPuxadorRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ProdutoPuxador(
                null,
                dto.nome(),
                dto.valor()
        );
    }

    public ProdutoPuxadorResponseDTO toResponseDTO(ProdutoPuxador entity) {
        if (entity == null) {
            return null;
        }
        return new ProdutoPuxadorResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getValor()
        );
    }
}
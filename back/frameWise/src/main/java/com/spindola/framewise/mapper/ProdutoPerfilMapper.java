package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ProdutoPerfilRequestDTO;
import com.spindola.framewise.dto.ProdutoPerfilResponseDTO;
import com.spindola.framewise.model.ProdutoPerfil;

@Component
public class ProdutoPerfilMapper {
    public ProdutoPerfil toEntity(ProdutoPerfilRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ProdutoPerfil(
                null,
                dto.nome(),
                dto.valor()
        );
    }

    public ProdutoPerfilResponseDTO toResponseDTO(ProdutoPerfil entity) {
        if (entity == null) {
            return null;
        }
        return new ProdutoPerfilResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getValor()
        );
    }
}

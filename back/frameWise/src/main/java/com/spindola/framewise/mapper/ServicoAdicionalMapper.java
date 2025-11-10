package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ServicoAdicionalRequestDTO;
import com.spindola.framewise.dto.ServicoAdicionalResponseDTO;
import com.spindola.framewise.model.ServicoAdicional;

@Component
public class ServicoAdicionalMapper {
    public ServicoAdicional toEntity(ServicoAdicionalRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new ServicoAdicional(
                null,
                dto.nome(),
                dto.valor()
        );
    }

    public ServicoAdicionalResponseDTO toResponseDTO(ServicoAdicional entity) {
        if (entity == null) {
            return null;
        }
        return new ServicoAdicionalResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getValor()
        );
    }
}

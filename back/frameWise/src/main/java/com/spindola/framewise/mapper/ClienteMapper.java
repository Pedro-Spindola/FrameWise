package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ClienteRequestDTO;
import com.spindola.framewise.dto.ClienteResponseDTO;
import com.spindola.framewise.model.Cliente;

@Component
public class ClienteMapper {
    public Cliente toEntity(ClienteRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Cliente(
                null, // ID é nulo na criação
                dto.nome(),
                dto.telefone(),
                dto.email(),
                dto.documento()
        );
    }

    public ClienteResponseDTO toResponseDTO(Cliente entity) {
        if (entity == null) {
            return null;
        }
        return new ClienteResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getTelefone(),
                entity.getEmail(),
                entity.getDocumento()
        );
    }
}

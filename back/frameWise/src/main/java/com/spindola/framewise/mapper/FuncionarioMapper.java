package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.FuncionarioRequestDTO;
import com.spindola.framewise.dto.FuncionarioResponseDTO;
import com.spindola.framewise.model.Funcionario;

@Component
public class FuncionarioMapper {
    public Funcionario toEntity(FuncionarioRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Funcionario(
                null,
                dto.nome(),
                dto.telefone(),
                dto.email(),
                dto.documento(),
                dto.senha()
        );
    }

    public FuncionarioResponseDTO toResponseDTO(Funcionario entity) {
        if (entity == null) {
            return null;
        }
        return new FuncionarioResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getTelefone(),
                entity.getEmail(),
                entity.getDocumento()
        );
    }
}

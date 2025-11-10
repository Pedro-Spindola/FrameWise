package com.spindola.framewise.mapper;

import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.InstituicaoDTO;
import com.spindola.framewise.model.Instituicao;

@Component
public class InstituicaoMapper {
    public Instituicao toEmbeddable(InstituicaoDTO dto) {
        if (dto == null) return null;
        return new Instituicao(dto.nome(), dto.telefone(), dto.email(), dto.documento());
    }

    public InstituicaoDTO toDTO(Instituicao embeddable) {
        if (embeddable == null) return null;
        return new InstituicaoDTO(embeddable.getNome(), embeddable.getTelefone(), embeddable.getEmail(), embeddable.getDocumento());
    }
}

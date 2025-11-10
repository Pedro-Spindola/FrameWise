package com.spindola.framewise.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ConfiguracaoResponseDTO;
import com.spindola.framewise.model.ConfiguracaoEmpresa;

@Component
public class ConfiguracaoMapper {
    @Autowired
    private InstituicaoMapper instituicaoMapper;
    
    public ConfiguracaoResponseDTO toResponseDTO(ConfiguracaoEmpresa entity) {
        if (entity == null) return null;
        
        return new ConfiguracaoResponseDTO(
            entity.getId(),
            entity.getMargemLucroPercentual(),
            entity.getImpostoPercentual(),
            entity.getComissaoVendedorPercentual(),
            instituicaoMapper.toDTO(entity.getDadosDaEmpresa())
        );
    }
}

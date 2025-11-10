package com.spindola.framewise.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spindola.framewise.dto.ConfiguracaoRequestDTO;
import com.spindola.framewise.dto.ConfiguracaoResponseDTO;
import com.spindola.framewise.mapper.ConfiguracaoMapper;
import com.spindola.framewise.mapper.InstituicaoMapper;
import com.spindola.framewise.model.ConfiguracaoEmpresa;
import com.spindola.framewise.model.Instituicao;
import com.spindola.framewise.repository.ConfiguracaoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ConfiguracaoService {
    @Autowired
    private ConfiguracaoRepository repository;

    @Autowired
    private ConfiguracaoMapper mapper;

    @Autowired // <-- Injetar o mapper de Instituicao
    private InstituicaoMapper instituicaoMapper;

    private static final Long CONFIG_ID = 1L;

    // GET (Sem mudanças)
    @Transactional(readOnly = true)
    public ConfiguracaoResponseDTO get() {
        ConfiguracaoEmpresa config = repository.findById(CONFIG_ID)
            .orElseGet(this::createDefaultConfig); 
        return mapper.toResponseDTO(config);
    }
    
    // UPDATE (Atualizado)
    @Transactional
    public ConfiguracaoResponseDTO update(ConfiguracaoRequestDTO dto) {
        // Validação (simples, pode melhorar)
        if (dto.margemLucroPercentual() == null || dto.impostoPercentual() == null || dto.comissaoVendedorPercentual() == null) {
            throw new IllegalArgumentException("Campos financeiros são obrigatórios.");
        }
        if (dto.dadosDaEmpresa() == null || dto.dadosDaEmpresa().nome() == null) {
            throw new IllegalArgumentException("Dados da empresa (pelo menos o nome) são obrigatórios.");
        }

        ConfiguracaoEmpresa config = repository.findById(CONFIG_ID)
            .orElseThrow(() -> new EntityNotFoundException("Configuração não encontrada."));

        // Atualiza os valores financeiros
        config.setMargemLucroPercentual(dto.margemLucroPercentual());
        config.setImpostoPercentual(dto.impostoPercentual());
        config.setComissaoVendedorPercentual(dto.comissaoVendedorPercentual());
        
        // Atualiza os dados da empresa (convertendo DTO para Embeddable)
        config.setDadosDaEmpresa(
            instituicaoMapper.toEmbeddable(dto.dadosDaEmpresa())
        );

        ConfiguracaoEmpresa updatedConfig = repository.save(config);
        return mapper.toResponseDTO(updatedConfig);
    }

    // createDefaultConfig (Atualizado)
    private ConfiguracaoEmpresa createDefaultConfig() {
        // Cria uma Instituicao vazia para evitar NullPointerException
        Instituicao defaultInstituicao = new Instituicao(
            "Minha Empresa (Edite)", // Valor padrão
            "(00) 0000-0000",      // Valor padrão
            "contato@empresa.com",  // Valor padrão
            "00.000.000/0001-00"    // Valor padrão
        );

        ConfiguracaoEmpresa defaultConfig = new ConfiguracaoEmpresa(
            CONFIG_ID,
            BigDecimal.ZERO, 
            BigDecimal.ZERO, 
            BigDecimal.ZERO,
            defaultInstituicao
        );
        return repository.save(defaultConfig);
    }
}

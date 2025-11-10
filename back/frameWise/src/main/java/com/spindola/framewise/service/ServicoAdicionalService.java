package com.spindola.framewise.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ServicoAdicionalRequestDTO;
import com.spindola.framewise.dto.ServicoAdicionalResponseDTO;
import com.spindola.framewise.mapper.ServicoAdicionalMapper;
import com.spindola.framewise.model.ServicoAdicional;
import com.spindola.framewise.repository.ServicoAdicionalRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ServicoAdicionalService {
    @Autowired
    private ServicoAdicionalRepository repository;

    @Autowired
    private ServicoAdicionalMapper mapper;

    // Método de validação
    private void validateServicoAdicional(ServicoAdicionalRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome do serviço é obrigatório.");
        }
        if (dto.valor() == null) {
            throw new IllegalArgumentException("Valor do serviço é obrigatório.");
        }
        if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do serviço não pode ser negativo.");
        }
    }

    // CREATE
    @Transactional
    public ServicoAdicionalResponseDTO create(ServicoAdicionalRequestDTO requestDTO) {
        validateServicoAdicional(requestDTO);
        ServicoAdicional servico = mapper.toEntity(requestDTO);
        ServicoAdicional savedServico = repository.save(servico);
        return mapper.toResponseDTO(savedServico);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ServicoAdicionalResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ServicoAdicionalResponseDTO getById(Long id) {
        ServicoAdicional servico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Serviço Adicional não encontrado com ID: " + id));
        return mapper.toResponseDTO(servico);
    }

    // UPDATE
    @Transactional
    public ServicoAdicionalResponseDTO update(Long id, ServicoAdicionalRequestDTO requestDTO) {
        validateServicoAdicional(requestDTO);
        ServicoAdicional servicoExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Serviço Adicional não encontrado com ID: " + id));

        servicoExistente.setNome(requestDTO.nome());
        servicoExistente.setValor(requestDTO.valor());

        ServicoAdicional updatedServico = repository.save(servicoExistente);
        return mapper.toResponseDTO(updatedServico);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Serviço Adicional não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }
}

package com.spindola.framewise.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ProdutoPuxadorRequestDTO;
import com.spindola.framewise.dto.ProdutoPuxadorResponseDTO;
import com.spindola.framewise.mapper.ProdutoPuxadorMapper;
import com.spindola.framewise.model.ProdutoPuxador;
import com.spindola.framewise.repository.ProdutoPuxadorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoPuxadorService {
    @Autowired
    private ProdutoPuxadorRepository repository;

    @Autowired
    private ProdutoPuxadorMapper mapper;

    // Método de validação
    private void validateProdutoPuxador(ProdutoPuxadorRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome do puxador é obrigatório.");
        }
        if (dto.valor() == null) {
            throw new IllegalArgumentException("Valor do puxador é obrigatório.");
        }
        if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do puxador não pode ser negativo.");
        }
    }

    // CREATE
    @Transactional
    public ProdutoPuxadorResponseDTO create(ProdutoPuxadorRequestDTO requestDTO) {
        validateProdutoPuxador(requestDTO);
        ProdutoPuxador puxador = mapper.toEntity(requestDTO);
        ProdutoPuxador savedPuxador = repository.save(puxador);
        return mapper.toResponseDTO(savedPuxador);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ProdutoPuxadorResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ProdutoPuxadorResponseDTO getById(Long id) {
        ProdutoPuxador puxador = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Puxador não encontrado com ID: " + id));
        return mapper.toResponseDTO(puxador);
    }

    // UPDATE
    @Transactional
    public ProdutoPuxadorResponseDTO update(Long id, ProdutoPuxadorRequestDTO requestDTO) {
        validateProdutoPuxador(requestDTO);
        ProdutoPuxador puxadorExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Puxador não encontrado com ID: " + id));

        puxadorExistente.setNome(requestDTO.nome());
        puxadorExistente.setValor(requestDTO.valor());

        ProdutoPuxador updatedPuxador = repository.save(puxadorExistente);
        return mapper.toResponseDTO(updatedPuxador);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Puxador não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }
}

package com.spindola.framewise.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ProdutoCorRequestDTO;
import com.spindola.framewise.dto.ProdutoCorResponseDTO;
import com.spindola.framewise.mapper.ProdutoCorMapper;
import com.spindola.framewise.model.ProdutoCor;
import com.spindola.framewise.repository.ProdutoCorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoCorService {
    @Autowired
    private ProdutoCorRepository repository;

    @Autowired
    private ProdutoCorMapper mapper;

    // Método de validação
    private void validateProdutoCor(ProdutoCorRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome da cor é obrigatório.");
        }
        if (dto.valor() == null) {
            throw new IllegalArgumentException("Valor da cor é obrigatório.");
        }
        if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor da cor não pode ser negativo.");
        }
    }

    // CREATE
    @Transactional
    public ProdutoCorResponseDTO create(ProdutoCorRequestDTO requestDTO) {
        validateProdutoCor(requestDTO);
        ProdutoCor cor = mapper.toEntity(requestDTO);
        ProdutoCor savedCor = repository.save(cor);
        return mapper.toResponseDTO(savedCor);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ProdutoCorResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ProdutoCorResponseDTO getById(Long id) {
        ProdutoCor cor = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cor não encontrada com ID: " + id));
        return mapper.toResponseDTO(cor);
    }

    // UPDATE
    @Transactional
    public ProdutoCorResponseDTO update(Long id, ProdutoCorRequestDTO requestDTO) {
        validateProdutoCor(requestDTO);
        ProdutoCor corExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cor não encontrada com ID: " + id));

        corExistente.setNome(requestDTO.nome());
        corExistente.setValor(requestDTO.valor());

        ProdutoCor updatedCor = repository.save(corExistente);
        return mapper.toResponseDTO(updatedCor);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Cor não encontrada com ID: " + id);
        }
        repository.deleteById(id);
    }
}

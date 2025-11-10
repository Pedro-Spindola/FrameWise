package com.spindola.framewise.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ProdutoVidroRequestDTO;
import com.spindola.framewise.dto.ProdutoVidroResponseDTO;
import com.spindola.framewise.mapper.ProdutoVidroMapper;
import com.spindola.framewise.model.ProdutoVidro;
import com.spindola.framewise.repository.ProdutoVidroRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoVidroService {
    @Autowired
    private ProdutoVidroRepository repository;

    @Autowired
    private ProdutoVidroMapper mapper;

    // Método de validação
    private void validateProdutoVidro(ProdutoVidroRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome do vidro é obrigatório.");
        }
        if (dto.valor() == null) {
            throw new IllegalArgumentException("Valor do vidro é obrigatório.");
        }
        if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do vidro não pode ser negativo.");
        }
    }

    // CREATE
    @Transactional
    public ProdutoVidroResponseDTO create(ProdutoVidroRequestDTO requestDTO) {
        validateProdutoVidro(requestDTO);
        ProdutoVidro vidro = mapper.toEntity(requestDTO);
        ProdutoVidro savedVidro = repository.save(vidro);
        return mapper.toResponseDTO(savedVidro);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ProdutoVidroResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ProdutoVidroResponseDTO getById(Long id) {
        ProdutoVidro vidro = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vidro não encontrado com ID: " + id));
        return mapper.toResponseDTO(vidro);
    }

    // UPDATE
    @Transactional
    public ProdutoVidroResponseDTO update(Long id, ProdutoVidroRequestDTO requestDTO) {
        validateProdutoVidro(requestDTO);
        ProdutoVidro vidroExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vidro não encontrado com ID: " + id));

        vidroExistente.setNome(requestDTO.nome());
        vidroExistente.setValor(requestDTO.valor());

        ProdutoVidro updatedVidro = repository.save(vidroExistente);
        return mapper.toResponseDTO(updatedVidro);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Vidro não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }
}

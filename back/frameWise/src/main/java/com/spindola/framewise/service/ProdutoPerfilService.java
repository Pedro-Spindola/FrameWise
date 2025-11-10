package com.spindola.framewise.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ProdutoPerfilRequestDTO;
import com.spindola.framewise.dto.ProdutoPerfilResponseDTO;
import com.spindola.framewise.mapper.ProdutoPerfilMapper;
import com.spindola.framewise.model.ProdutoPerfil;
import com.spindola.framewise.repository.ProdutoPerfilRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoPerfilService {

    @Autowired
    private ProdutoPerfilRepository repository;

    @Autowired
    private ProdutoPerfilMapper mapper;

    // Método de validação
    private void validateProdutoPerfil(ProdutoPerfilRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome do perfil é obrigatório.");
        }
        if (dto.valor() == null) {
            throw new IllegalArgumentException("Valor do perfil é obrigatório.");
        }
        if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do perfil não pode ser negativo.");
        }
    }

    // CREATE
    @Transactional
    public ProdutoPerfilResponseDTO create(ProdutoPerfilRequestDTO requestDTO) {
        validateProdutoPerfil(requestDTO);
        ProdutoPerfil perfil = mapper.toEntity(requestDTO);
        ProdutoPerfil savedPerfil = repository.save(perfil);
        return mapper.toResponseDTO(savedPerfil);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ProdutoPerfilResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ProdutoPerfilResponseDTO getById(Long id) {
        ProdutoPerfil perfil = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Perfil não encontrado com ID: " + id));
        return mapper.toResponseDTO(perfil);
    }

    // UPDATE
    @Transactional
    public ProdutoPerfilResponseDTO update(Long id, ProdutoPerfilRequestDTO requestDTO) {
        validateProdutoPerfil(requestDTO);
        ProdutoPerfil perfilExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Perfil não encontrado com ID: " + id));

        perfilExistente.setNome(requestDTO.nome());
        perfilExistente.setValor(requestDTO.valor());

        ProdutoPerfil updatedPerfil = repository.save(perfilExistente);
        return mapper.toResponseDTO(updatedPerfil);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Perfil não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }
}
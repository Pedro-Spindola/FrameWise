package com.spindola.framewise.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.spindola.framewise.dto.ClienteRequestDTO;
import com.spindola.framewise.dto.ClienteResponseDTO;
import com.spindola.framewise.mapper.ClienteMapper;
import com.spindola.framewise.model.Cliente;
import com.spindola.framewise.repository.ClienteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repository;

    @Autowired
    private ClienteMapper mapper;

    // Método de validação (chamado por create e update)
    private void validateCliente(ClienteRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório.");
        }
        if (!StringUtils.hasText(dto.email())) {
            throw new IllegalArgumentException("Email do cliente é obrigatório.");
        }
        if (!dto.email().contains("@") || !dto.email().contains(".")) {
            throw new IllegalArgumentException("Formato do email é inválido.");
        }
        if (!StringUtils.hasText(dto.documento())) {
            throw new IllegalArgumentException("Documento (CPF/CNPJ) é obrigatório.");
        }
        // Telefone é opcional, então não validamos
    }

    // CREATE
    @Transactional
    public ClienteResponseDTO create(ClienteRequestDTO requestDTO) {
        // 1. Validar dados
        validateCliente(requestDTO);
        
        // 2. Converter DTO para Entidade
        Cliente cliente = mapper.toEntity(requestDTO);
        
        // 3. Salvar no banco
        Cliente savedCliente = repository.save(cliente);
        
        // 4. Converter Entidade salva para DTO de Resposta
        return mapper.toResponseDTO(savedCliente);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDTO) // Mapeia cada entidade para DTO
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public ClienteResponseDTO getById(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com ID: " + id));
        return mapper.toResponseDTO(cliente);
    }

    // UPDATE
    @Transactional
    public ClienteResponseDTO update(Long id, ClienteRequestDTO requestDTO) {
        // 1. Validar dados da requisição
        validateCliente(requestDTO);

        // 2. Buscar o cliente existente no banco
        Cliente clienteExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com ID: " + id));

        // 3. Atualizar os campos do cliente existente
        clienteExistente.setNome(requestDTO.nome());
        clienteExistente.setTelefone(requestDTO.telefone());
        clienteExistente.setEmail(requestDTO.email());
        clienteExistente.setDocumento(requestDTO.documento());

        // 4. Salvar as alterações
        Cliente updatedCliente = repository.save(clienteExistente);
        
        // 5. Retornar o DTO atualizado
        return mapper.toResponseDTO(updatedCliente);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        // 1. Verificar se o cliente existe antes de deletar
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Cliente não encontrado com ID: " + id);
        }
        
        // 2. Deletar
        repository.deleteById(id);
    }
}

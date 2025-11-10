package com.spindola.framewise.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import com.spindola.framewise.dto.FuncionarioRequestDTO;
import com.spindola.framewise.dto.FuncionarioResponseDTO;
import com.spindola.framewise.dto.LoginRequestDTO;
import com.spindola.framewise.mapper.FuncionarioMapper;
import com.spindola.framewise.model.Funcionario;
import com.spindola.framewise.repository.FuncionarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private FuncionarioMapper funcionarioMapper; // Injetamos o Mapper

    // Método de validação privada
    private void validateFuncionario(FuncionarioRequestDTO dto) {
        if (!StringUtils.hasText(dto.nome())) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (!StringUtils.hasText(dto.email())) {
            throw new IllegalArgumentException("Email é obrigatório.");
        }
        // Exemplo de uma validação de formato simples
        if (!dto.email().contains("@")) {
            throw new IllegalArgumentException("Formato do email é inválido.");
        }
        if (!StringUtils.hasText(dto.documento())) {
            throw new IllegalArgumentException("Documento é obrigatório.");
        }
        if (!StringUtils.hasText(dto.senha())) {
            throw new IllegalArgumentException("Senha é obrigatória.");
        }
        if (dto.senha().length() < 6) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 6 caracteres.");
        }
    }

    // CREATE
    @Transactional
    public FuncionarioResponseDTO create(FuncionarioRequestDTO requestDTO) {
        // 1. Validação primeiro
        validateFuncionario(requestDTO);
        
        // 2. Mapeamento
        Funcionario funcionario = funcionarioMapper.toEntity(requestDTO);
        
        // 3. Salvar
        Funcionario savedFuncionario = repository.save(funcionario);
        
        // 4. Mapear para resposta
        return funcionarioMapper.toResponseDTO(savedFuncionario);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<FuncionarioResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                // Usamos a referência do método do funcionarioMapper
                .map(funcionarioMapper::toResponseDTO) 
                .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public FuncionarioResponseDTO getById(Long id) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Funcionário não encontrado com ID: " + id));
        return funcionarioMapper.toResponseDTO(funcionario);
    }

    // UPDATE
    @Transactional
    public FuncionarioResponseDTO update(Long id, FuncionarioRequestDTO requestDTO) {
        // 1. Validação dos dados que chegaram
        validateFuncionario(requestDTO);

        // 2. Busca o funcionário existente
        Funcionario funcionarioExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Funcionário não encontrado com ID: " + id));

        // 3. Atualiza os campos (o funcionarioMapper "toEntity" não serve aqui,
        //    pois ele cria um objeto NOVO, e queremos ATUALIZAR um existente)
        funcionarioExistente.setNome(requestDTO.nome());
        funcionarioExistente.setTelefone(requestDTO.telefone());
        funcionarioExistente.setEmail(requestDTO.email());
        funcionarioExistente.setDocumento(requestDTO.documento());

        // A senha só deve ser atualizada se for fornecida uma nova
        if (StringUtils.hasText(requestDTO.senha())) {
            funcionarioExistente.setSenha(requestDTO.senha());
        }

        // 4. Salvar
        Funcionario updatedFuncionario = repository.save(funcionarioExistente);
        
        // 5. Mapear para resposta
        return funcionarioMapper.toResponseDTO(updatedFuncionario);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Funcionário não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    public FuncionarioResponseDTO autenticar(LoginRequestDTO request) {
        Funcionario funcionario = repository.findByEmail(request.email())
            .orElseThrow(() -> new EntityNotFoundException("Credenciais de login incorretas."));

        if (!funcionario.getSenha().equals(request.senha())) {
            throw new EntityNotFoundException("Credenciais de login incorretas.");
        }

        return funcionarioMapper.toResponseDTO(funcionario);
    }
}

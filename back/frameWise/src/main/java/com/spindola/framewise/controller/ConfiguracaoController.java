package com.spindola.framewise.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spindola.framewise.dto.ConfiguracaoRequestDTO;
import com.spindola.framewise.dto.ConfiguracaoResponseDTO;
import com.spindola.framewise.service.ConfiguracaoService;

@RestController
@RequestMapping("/api/v1/configuracao")
public class ConfiguracaoController {
    @Autowired
    private ConfiguracaoService service;

    // GET para buscar a configuração (sempre ID 1)
    @GetMapping
    public ResponseEntity<ConfiguracaoResponseDTO> get() {
        ConfiguracaoResponseDTO response = service.get();
        return ResponseEntity.ok(response);
    }

    // PUT para atualizar a configuração (sempre ID 1)
    @PutMapping
    public ResponseEntity<ConfiguracaoResponseDTO> update(@RequestBody ConfiguracaoRequestDTO requestDTO) {
        ConfiguracaoResponseDTO response = service.update(requestDTO);
        return ResponseEntity.ok(response);
    }
}

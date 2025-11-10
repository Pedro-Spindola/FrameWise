package com.spindola.framewise.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spindola.framewise.dto.ServicoAdicionalRequestDTO;
import com.spindola.framewise.dto.ServicoAdicionalResponseDTO;
import com.spindola.framewise.service.ServicoAdicionalService;

@RestController
@RequestMapping("/api/v1/servico-adicional")
public class ServicoAdicionalController {
    @Autowired
    private ServicoAdicionalService service;

    @PostMapping
    public ResponseEntity<ServicoAdicionalResponseDTO> create(@RequestBody ServicoAdicionalRequestDTO requestDTO) {
        ServicoAdicionalResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ServicoAdicionalResponseDTO>> getAll() {
        List<ServicoAdicionalResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicoAdicionalResponseDTO> getById(@PathVariable Long id) {
        ServicoAdicionalResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicoAdicionalResponseDTO> update(@PathVariable Long id, @RequestBody ServicoAdicionalRequestDTO requestDTO) {
        ServicoAdicionalResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

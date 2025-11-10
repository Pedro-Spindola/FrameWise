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

import com.spindola.framewise.dto.FuncionarioRequestDTO;
import com.spindola.framewise.dto.FuncionarioResponseDTO;
import com.spindola.framewise.dto.LoginRequestDTO;
import com.spindola.framewise.service.FuncionarioService;

@RestController
@RequestMapping("/api/v1/funcionario")
public class FuncionarioController {
    @Autowired
    private FuncionarioService service;

    // CREATE
    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> create(@RequestBody FuncionarioRequestDTO requestDTO) { // <-- @Valid removido
        FuncionarioResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<FuncionarioResponseDTO> login(@RequestBody LoginRequestDTO request) {
        FuncionarioResponseDTO response = service.autenticar(request);
        return ResponseEntity.ok(response);
    }

    // READ (All)
    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> getAll() {
        List<FuncionarioResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    // READ (By Id)
    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> getById(@PathVariable Long id) {
        FuncionarioResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> update(@PathVariable Long id, @RequestBody FuncionarioRequestDTO requestDTO) { // <-- @Valid removido
        FuncionarioResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

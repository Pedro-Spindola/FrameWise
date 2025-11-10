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

import com.spindola.framewise.dto.ProdutoPerfilRequestDTO;
import com.spindola.framewise.dto.ProdutoPerfilResponseDTO;
import com.spindola.framewise.service.ProdutoPerfilService;

@RestController
@RequestMapping("/api/v1/produto/perfil")
public class ProdutoPerfilController {
    @Autowired
    private ProdutoPerfilService service;

    @PostMapping
    public ResponseEntity<ProdutoPerfilResponseDTO> create(@RequestBody ProdutoPerfilRequestDTO requestDTO) {
        ProdutoPerfilResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoPerfilResponseDTO>> getAll() {
        List<ProdutoPerfilResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoPerfilResponseDTO> getById(@PathVariable Long id) {
        ProdutoPerfilResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoPerfilResponseDTO> update(@PathVariable Long id, @RequestBody ProdutoPerfilRequestDTO requestDTO) {
        ProdutoPerfilResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

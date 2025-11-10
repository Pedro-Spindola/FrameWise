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

import com.spindola.framewise.dto.ProdutoVidroRequestDTO;
import com.spindola.framewise.dto.ProdutoVidroResponseDTO;
import com.spindola.framewise.service.ProdutoVidroService;

@RestController
@RequestMapping("/api/v1/produto/vidro")
public class ProdutoVidroController {
    @Autowired
    private ProdutoVidroService service;

    @PostMapping
    public ResponseEntity<ProdutoVidroResponseDTO> create(@RequestBody ProdutoVidroRequestDTO requestDTO) {
        ProdutoVidroResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoVidroResponseDTO>> getAll() {
        List<ProdutoVidroResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoVidroResponseDTO> getById(@PathVariable Long id) {
        ProdutoVidroResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoVidroResponseDTO> update(@PathVariable Long id, @RequestBody ProdutoVidroRequestDTO requestDTO) {
        ProdutoVidroResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

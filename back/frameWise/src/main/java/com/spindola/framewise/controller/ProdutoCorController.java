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

import com.spindola.framewise.dto.ProdutoCorRequestDTO;
import com.spindola.framewise.dto.ProdutoCorResponseDTO;
import com.spindola.framewise.service.ProdutoCorService;

@RestController
@RequestMapping("/api/v1/produto/cor")
public class ProdutoCorController {
    @Autowired
    private ProdutoCorService service;

    @PostMapping
    public ResponseEntity<ProdutoCorResponseDTO> create(@RequestBody ProdutoCorRequestDTO requestDTO) {
        ProdutoCorResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoCorResponseDTO>> getAll() {
        List<ProdutoCorResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoCorResponseDTO> getById(@PathVariable Long id) {
        ProdutoCorResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoCorResponseDTO> update(@PathVariable Long id, @RequestBody ProdutoCorRequestDTO requestDTO) {
        ProdutoCorResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

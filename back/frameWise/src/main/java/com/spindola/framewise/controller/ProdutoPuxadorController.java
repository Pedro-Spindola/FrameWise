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

import com.spindola.framewise.dto.ProdutoPuxadorRequestDTO;
import com.spindola.framewise.dto.ProdutoPuxadorResponseDTO;
import com.spindola.framewise.service.ProdutoPuxadorService;

@RestController
@RequestMapping("/api/v1/produto/puxador")
public class ProdutoPuxadorController {
    @Autowired
    private ProdutoPuxadorService service;

    @PostMapping
    public ResponseEntity<ProdutoPuxadorResponseDTO> create(@RequestBody ProdutoPuxadorRequestDTO requestDTO) {
        ProdutoPuxadorResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoPuxadorResponseDTO>> getAll() {
        List<ProdutoPuxadorResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoPuxadorResponseDTO> getById(@PathVariable Long id) {
        ProdutoPuxadorResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoPuxadorResponseDTO> update(@PathVariable Long id, @RequestBody ProdutoPuxadorRequestDTO requestDTO) {
        ProdutoPuxadorResponseDTO response = service.update(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

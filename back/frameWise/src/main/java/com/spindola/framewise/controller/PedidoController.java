package com.spindola.framewise.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spindola.framewise.dto.PedidoRequestDTO;
import com.spindola.framewise.dto.PedidoResponseDTO;
import com.spindola.framewise.service.PedidoService;

@RestController
@RequestMapping("/api/v1/pedido")
public class PedidoController {
    @Autowired
    private PedidoService service;

    // CREATE
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> create(@RequestBody PedidoRequestDTO requestDTO) {
        PedidoResponseDTO response = service.create(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // READ (All)
    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> getAll() {
        List<PedidoResponseDTO> responseList = service.getAll();
        return ResponseEntity.ok(responseList);
    }

    // READ (By Id)
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> getById(@PathVariable Long id) {
        PedidoResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.demo.controller;

import com.example.demo.dto.PartidaDTO;
import com.example.demo.entity.Partida;
import com.example.demo.service.PartidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/partidas")
@RequiredArgsConstructor
public class PartidaController {

    private final PartidaService service;

    @PostMapping
    public ResponseEntity<Partida> criar(
            @RequestBody PartidaDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<List<Partida>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Partida> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Partida> atualizar(
            @PathVariable Long id,
            @RequestBody PartidaDTO dto) {

        return ResponseEntity.ok(
                service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/selecao/{selecaoId}")
    public ResponseEntity<List<Partida>> listarPorSelecao(
            @PathVariable Long selecaoId) {

        return ResponseEntity.ok(
                service.listarPorSelecao(selecaoId));
    }
}
package com.example.demo.controller;

import com.example.demo.dto.JogadorDTO;
import com.example.demo.entity.Jogador;
import com.example.demo.service.JogadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogadores")
@RequiredArgsConstructor
public class JogadorController {

    private final JogadorService service;

    @PostMapping
    public ResponseEntity<Jogador> criar(
            @RequestBody JogadorDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<List<Jogador>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogador> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jogador> atualizar(
            @PathVariable Long id,
            @RequestBody JogadorDTO dto) {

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
    public ResponseEntity<List<Jogador>> listarPorSelecao(
            @PathVariable Long selecaoId) {

        return ResponseEntity.ok(
                service.listarPorSelecao(selecaoId));
    }
}
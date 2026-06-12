package com.example.demo.service;

import com.example.demo.dto.JogadorDTO;
import com.example.demo.entity.Jogador;

import java.util.List;

public interface JogadorService {

    Jogador salvar(JogadorDTO dto);

    List<Jogador> listar();

    Jogador buscarPorId(Long id);

    Jogador atualizar(Long id, JogadorDTO dto);

    void deletar(Long id);

    List<Jogador> listarPorSelecao(Long selecaoId);
}
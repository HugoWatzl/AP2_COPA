package com.example.demo.service;

import com.example.demo.dto.PartidaDTO;
import com.example.demo.entity.Partida;

import java.util.List;

public interface PartidaService {

    Partida salvar(PartidaDTO dto);

    List<Partida> listar();

    Partida buscarPorId(Long id);

    Partida atualizar(Long id, PartidaDTO dto);

    void deletar(Long id);

    List<Partida> listarPorSelecao(Long selecaoId);
}
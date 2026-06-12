package com.example.demo.service;

import com.example.demo.dto.SelecaoDTO;
import com.example.demo.entity.Selecao;

import java.util.List;

public interface SelecaoService {

    Selecao salvar(SelecaoDTO dto);

    List<Selecao> listar();

    Selecao buscarPorId(Long id);

    Selecao atualizar(Long id, SelecaoDTO dto);

    void deletar(Long id);
}
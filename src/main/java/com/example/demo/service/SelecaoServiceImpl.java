package com.example.demo.service;

import com.example.demo.dto.SelecaoDTO;
import com.example.demo.entity.Selecao;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SelecaoServiceImpl implements SelecaoService {

    private final SelecaoRepository repository;

    @Override
    public Selecao salvar(SelecaoDTO dto) {

        Selecao selecao = Selecao.builder()
                .pais(dto.getPais())
                .tecnico(dto.getTecnico())
                .rankingFifa(dto.getRankingFifa())
                .build();

        return repository.save(selecao);
    }

    @Override
    public List<Selecao> listar() {
        return repository.findAll();
    }

    @Override
    public Selecao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Seleção não encontrada com id: " + id));
    }

    @Override
    public Selecao atualizar(Long id, SelecaoDTO dto) {

        Selecao selecao = buscarPorId(id);

        selecao.setPais(dto.getPais());
        selecao.setTecnico(dto.getTecnico());
        selecao.setRankingFifa(dto.getRankingFifa());

        return repository.save(selecao);
    }

    @Override
    public void deletar(Long id) {
        repository.delete(buscarPorId(id));
    }
}
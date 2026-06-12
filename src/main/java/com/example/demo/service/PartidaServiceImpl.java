package com.example.demo.service;

import com.example.demo.dto.PartidaDTO;
import com.example.demo.entity.Partida;
import com.example.demo.entity.Selecao;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.PartidaRepository;
import com.example.demo.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PartidaServiceImpl implements PartidaService {

    private final PartidaRepository partidaRepository;
    private final SelecaoRepository selecaoRepository;

    @Override
    public Partida salvar(PartidaDTO dto) {

        List<Selecao> selecoes =
                selecaoRepository.findAllById(dto.getSelecoesIds());

        Partida partida = Partida.builder()
                .data(dto.getData())
                .estadio(dto.getEstadio())
                .fase(dto.getFase())
                .placar(dto.getPlacar())
                .selecoes(selecoes)
                .build();

        return partidaRepository.save(partida);
    }

    @Override
    public List<Partida> listar() {
        return partidaRepository.findAll();
    }

    @Override
    public Partida buscarPorId(Long id) {
        return partidaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Partida não encontrada"));
    }

    @Override
    public Partida atualizar(Long id, PartidaDTO dto) {

        Partida partida = buscarPorId(id);

        List<Selecao> selecoes =
                selecaoRepository.findAllById(dto.getSelecoesIds());

        partida.setData(dto.getData());
        partida.setEstadio(dto.getEstadio());
        partida.setFase(dto.getFase());
        partida.setPlacar(dto.getPlacar());
        partida.setSelecoes(selecoes);

        return partidaRepository.save(partida);
    }

    @Override
    public void deletar(Long id) {
        partidaRepository.delete(buscarPorId(id));
    }

    @Override
    public List<Partida> listarPorSelecao(Long selecaoId) {
        return partidaRepository.findBySelecoesId(selecaoId);
    }
}
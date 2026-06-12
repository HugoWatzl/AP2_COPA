package com.example.demo.service;

import com.example.demo.dto.JogadorDTO;
import com.example.demo.entity.Jogador;
import com.example.demo.entity.Selecao;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.JogadorRepository;
import com.example.demo.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JogadorServiceImpl implements JogadorService {

    private final JogadorRepository jogadorRepository;
    private final SelecaoRepository selecaoRepository;

    @Override
    public Jogador salvar(JogadorDTO dto) {

        Selecao selecao = selecaoRepository.findById(dto.getSelecaoId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Seleção não encontrada"));

        Jogador jogador = Jogador.builder()
                .nome(dto.getNome())
                .numeroCamisa(dto.getNumeroCamisa())
                .posicao(dto.getPosicao())
                .idade(dto.getIdade())
                .selecao(selecao)
                .build();

        return jogadorRepository.save(jogador);
    }

    @Override
    public List<Jogador> listar() {
        return jogadorRepository.findAll();
    }

    @Override
    public Jogador buscarPorId(Long id) {
        return jogadorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Jogador não encontrado"));
    }

    @Override
    public Jogador atualizar(Long id, JogadorDTO dto) {

        Jogador jogador = buscarPorId(id);

        Selecao selecao = selecaoRepository.findById(dto.getSelecaoId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Seleção não encontrada"));

        jogador.setNome(dto.getNome());
        jogador.setNumeroCamisa(dto.getNumeroCamisa());
        jogador.setPosicao(dto.getPosicao());
        jogador.setIdade(dto.getIdade());
        jogador.setSelecao(selecao);

        return jogadorRepository.save(jogador);
    }

    @Override
    public void deletar(Long id) {
        jogadorRepository.delete(buscarPorId(id));
    }

    @Override
    public List<Jogador> listarPorSelecao(Long selecaoId) {
        return jogadorRepository.findBySelecaoId(selecaoId);
    }
}
package com.example.demo.repository;


import com.example.demo.entity.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JogadorRepository
        extends JpaRepository<Jogador, Long> {

    List<Jogador> findBySelecaoId(Long selecaoId);
}
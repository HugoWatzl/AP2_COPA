package com.example.demo.repository;


import com.example.demo.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository
        extends JpaRepository<Partida, Long> {

    List<Partida> findBySelecoesId(Long selecaoId);
}
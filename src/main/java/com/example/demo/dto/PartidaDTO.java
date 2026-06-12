package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartidaDTO {

    private Long id;

    private LocalDate data;

    private String estadio;

    private String fase;

    private String placar;

    private List<Long> selecoesIds;
}
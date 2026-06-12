package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SelecaoDTO {

    private Long id;

    private String pais;

    private String tecnico;

    private Integer rankingFifa;
}
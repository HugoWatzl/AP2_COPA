package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JogadorDTO {

    private Long id;

    private String nome;

    private Integer numeroCamisa;

    private String posicao;

    private Integer idade;

    private Long selecaoId;
}
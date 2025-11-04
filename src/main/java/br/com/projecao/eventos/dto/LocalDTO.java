package br.com.projecao.eventos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// DTO para criar e listar Locais
public record LocalDTO(
        Long id,

        @NotBlank(message = "O nome do local é obrigatório") // [cite: 61]
        String nome,

        @NotBlank(message = "O endereço é obrigatório")
        String endereco,

        @NotNull(message = "A capacidade é obrigatória")
        @Min(value = 1, message = "A capacidade deve ser de no mínimo 1")
        Integer capacidade
) {}
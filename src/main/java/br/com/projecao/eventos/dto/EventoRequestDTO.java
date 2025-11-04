package br.com.projecao.eventos.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

// DTO para Criar/Atualizar um Evento
public record EventoRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        String descricao,

        @NotNull(message = "Data é obrigatória")
        @FutureOrPresent(message = "A data do evento não pode ser no passado")
        LocalDateTime data,

        @NotNull(message = "O ID do local é obrigatório")
        Long localId
) {}
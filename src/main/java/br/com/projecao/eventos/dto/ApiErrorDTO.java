package br.com.projecao.eventos.dto;

import java.time.LocalDateTime;

// DTO que será retornado como JSON em caso de erro
public record ApiErrorDTO(
        String mensagem,
        int status,
        LocalDateTime timestamp
) {}
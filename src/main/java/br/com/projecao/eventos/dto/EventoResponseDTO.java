package br.com.projecao.eventos.dto;

import java.time.LocalDateTime;
import java.util.List; // Importe o List

// DTO para Listar/Retornar um Evento
public record EventoResponseDTO(
        Long id,
        String nome,
        String descricao,
        LocalDateTime data,
        LocalDTO local,
        List<ParticipanteDTO> participantes // <-- ADICIONE ESTE CAMPO
) {}
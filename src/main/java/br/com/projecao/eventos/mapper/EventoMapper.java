package br.com.projecao.eventos.mapper;

import br.com.projecao.eventos.dto.EventoRequestDTO;
import br.com.projecao.eventos.dto.EventoResponseDTO;
import br.com.projecao.eventos.dto.LocalDTO; // Importe o LocalDTO
import br.com.projecao.eventos.dto.ParticipanteDTO; // Importe o ParticipanteDTO
import br.com.projecao.eventos.model.Evento;
import br.com.projecao.eventos.model.Local;

import java.util.ArrayList; // Importe o ArrayList
import java.util.List; // Importe o List
import java.util.stream.Collectors; // Importe o Collectors

public class EventoMapper {

    // Converte de Entidade para DTO de Resposta
    public static EventoResponseDTO toResponseDTO(Evento evento) {
        if (evento == null) {
            return null;
        }

        // Converte o Local (entidade) para LocalDTO
        LocalDTO localDTO = LocalMapper.toDTO(evento.getLocal());

        // --- INÍCIO DA MODIFICAÇÃO ---

        // Converte a lista de Entidades Participante para DTOs
        List<ParticipanteDTO> participantesDTOs = new ArrayList<>();
        if (evento.getParticipantes() != null) {
            participantesDTOs = evento.getParticipantes()
                    .stream()
                    .map(ParticipanteMapper::toDTO) // Reutiliza o mapper que já temos
                    .collect(Collectors.toList());
        }

        // --- FIM DA MODIFICAÇÃO ---

        return new EventoResponseDTO(
                evento.getId(),
                evento.getNome(),
                evento.getDescricao(),
                evento.getData(),
                localDTO,
                participantesDTOs // <-- Passe a nova lista aqui
        );
    }

    // Converte de DTO de Requisição para Entidade (este método não muda)
    public static Evento toEntity(EventoRequestDTO dto) {
        // ... (código existente, sem alteração)
        if (dto == null) {
            return null;
        }
        Evento evento = new Evento();
        evento.setNome(dto.nome());
        evento.setDescricao(dto.descricao());
        evento.setData(dto.data());
        return evento;
    }
}
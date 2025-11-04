package br.com.projecao.eventos.mapper;

import br.com.projecao.eventos.dto.ParticipanteDTO;
import br.com.projecao.eventos.model.Participante;

public class ParticipanteMapper {

    // Converte Entidade para DTO
    public static ParticipanteDTO toDTO(Participante participante) {
        return new ParticipanteDTO(
                participante.getId(),
                participante.getNome(),
                participante.getEmail()
        );
    }

    // Converte DTO para Entidade
    public static Participante toEntity(ParticipanteDTO dto) {
        Participante participante = new Participante();
        participante.setId(dto.id());
        participante.setNome(dto.nome());
        participante.setEmail(dto.email());
        return participante;
    }
}
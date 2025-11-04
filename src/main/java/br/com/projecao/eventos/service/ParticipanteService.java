package br.com.projecao.eventos.service;

import br.com.projecao.eventos.dto.ParticipanteDTO;
import br.com.projecao.eventos.exception.RegraDeNegocioException; // IMPORT
import br.com.projecao.eventos.mapper.ParticipanteMapper;
import br.com.projecao.eventos.model.Participante;
import br.com.projecao.eventos.repository.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParticipanteService {

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Transactional
    public ParticipanteDTO cadastrarParticipante(ParticipanteDTO dto) {
        // Regra de negócio: Verificar se o email já existe
        if (participanteRepository.findByEmail(dto.email()).isPresent()) {
            // MODIFICADO
            throw new RegraDeNegocioException("Email já cadastrado: " + dto.email());
        }

        Participante participante = ParticipanteMapper.toEntity(dto);
        Participante salvo = participanteRepository.save(participante);
        return ParticipanteMapper.toDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<ParticipanteDTO> listarParticipantes() {
        return participanteRepository.findAll()
                .stream()
                .map(ParticipanteMapper::toDTO)
                .collect(Collectors.toList());
    }
}
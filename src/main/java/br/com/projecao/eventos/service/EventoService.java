package br.com.projecao.eventos.service;

import br.com.projecao.eventos.dto.EventoRequestDTO;
import br.com.projecao.eventos.dto.EventoResponseDTO;
import br.com.projecao.eventos.exception.RecursoNaoEncontradoException; // IMPORT
import br.com.projecao.eventos.exception.RegraDeNegocioException;       // IMPORT
import br.com.projecao.eventos.mapper.EventoMapper;
import br.com.projecao.eventos.model.Evento;
import br.com.projecao.eventos.model.Local;
import br.com.projecao.eventos.model.Participante;
import br.com.projecao.eventos.repository.EventoRepository;
import br.com.projecao.eventos.repository.LocalRepository;
import br.com.projecao.eventos.repository.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;
    @Autowired
    private LocalRepository localRepository;
    @Autowired
    private ParticipanteRepository participanteRepository;

    // Lógica para POST /eventos
    @Transactional
    public EventoResponseDTO criarEvento(EventoRequestDTO requestDTO) {
        Local local = localRepository.findById(requestDTO.localId())
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Local não encontrado! ID: " + requestDTO.localId()));

        Evento evento = EventoMapper.toEntity(requestDTO);
        evento.setLocal(local);
        Evento eventoSalvo = eventoRepository.save(evento);
        return EventoMapper.toResponseDTO(eventoSalvo);
    }

    // Lógica para GET /eventos
    @Transactional(readOnly = true)
    public List<EventoResponseDTO> listarEventos() {
        return eventoRepository.findAll().stream()
                .map(EventoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Lógica para GET /eventos/{id}
    @Transactional(readOnly = true)
    public EventoResponseDTO buscarPorId(Long id) {
        Evento evento = eventoRepository.findById(id)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado! ID: " + id));
        return EventoMapper.toResponseDTO(evento);
    }

    // Lógica para PUT /eventos/{id}
    @Transactional
    public EventoResponseDTO atualizarEvento(Long id, EventoRequestDTO requestDTO) {
        Evento eventoExistente = eventoRepository.findById(id)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado! ID: " + id));

        if (!eventoExistente.getLocal().getId().equals(requestDTO.localId())) {
            Local novoLocal = localRepository.findById(requestDTO.localId())
                    // MODIFICADO
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Local não encontrado! ID: " + requestDTO.localId()));
            eventoExistente.setLocal(novoLocal);
        }

        eventoExistente.setNome(requestDTO.nome());
        eventoExistente.setDescricao(requestDTO.descricao());
        eventoExistente.setData(requestDTO.data());

        Evento eventoAtualizado = eventoRepository.save(eventoExistente);
        return EventoMapper.toResponseDTO(eventoAtualizado);
    }

    // Lógica para DELETE /eventos/{id}
    @Transactional
    public void excluirEvento(Long id) {
        if (!eventoRepository.existsById(id)) {
            // MODIFICADO
            throw new RecursoNaoEncontradoException("Evento não encontrado! ID: " + id);
        }
        eventoRepository.deleteById(id);
    }

    // Lógica para Adicionar Participante
    @Transactional
    public EventoResponseDTO adicionarParticipante(Long eventoId, Long participanteId) {
        Participante participante = participanteRepository.findById(participanteId)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Participante não encontrado! ID: " + participanteId));

        Evento evento = eventoRepository.findById(eventoId)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado! ID: " + eventoId));

        Local local = evento.getLocal();
        int capacidade = local.getCapacidade();

        if (evento.getParticipantes() == null) {
            evento.setParticipantes(new ArrayList<>());
        }
        int inscritos = evento.getParticipantes().size();

        // APLICAÇÃO DA REGRA DE NEGÓCIO
        if (inscritos >= capacidade) {
            // MODIFICADO
            throw new RegraDeNegocioException("Não foi possível adicionar participante. O evento no local '"
                    + local.getNome() + "' está lotado. Capacidade: " + capacidade);
        }

        if (evento.getParticipantes().contains(participante)) {
            // MODIFICADO
            throw new RegraDeNegocioException("Participante " + participante.getNome() + " já inscrito neste evento.");
        }

        evento.getParticipantes().add(participante);
        Evento eventoSalvo = eventoRepository.save(evento);
        return EventoMapper.toResponseDTO(eventoSalvo);
    }

    // Lógica para Remover Participante
    @Transactional
    public void removerParticipante(Long eventoId, Long participanteId) {
        Participante participante = participanteRepository.findById(participanteId)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Participante não encontrado! ID: " + participanteId));

        Evento evento = eventoRepository.findById(eventoId)
                // MODIFICADO
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado! ID: " + eventoId));

        if (evento.getParticipantes() == null || !evento.getParticipantes().contains(participante)) {
            // MODIFICADO
            throw new RegraDeNegocioException("Participante " + participante.getNome() + " não está inscrito neste evento.");
        }

        evento.getParticipantes().remove(participante);
        eventoRepository.save(evento);
    }
}
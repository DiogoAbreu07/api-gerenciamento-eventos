package br.com.projecao.eventos.controller;

import br.com.projecao.eventos.dto.EventoRequestDTO;
import br.com.projecao.eventos.dto.EventoResponseDTO;      // <--- IMPORT ADICIONADO
import br.com.projecao.eventos.service.EventoService;       // <--- IMPORT ADICIONADO
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired; // <--- IMPORT ADICIONADO
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // POST /eventos
    @PostMapping
    public ResponseEntity<EventoResponseDTO> cadastrarEvento(@Valid @RequestBody EventoRequestDTO dto) {
        EventoResponseDTO novoEvento = eventoService.criarEvento(dto);
        return new ResponseEntity<>(novoEvento, HttpStatus.CREATED);
    }

    // GET /eventos
    @GetMapping
    public ResponseEntity<List<EventoResponseDTO>> listarEventos() {
        List<EventoResponseDTO> eventos = eventoService.listarEventos();
        return ResponseEntity.ok(eventos);
    }

    // GET /eventos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> buscarEventoPorId(@PathVariable Long id) {
        EventoResponseDTO evento = eventoService.buscarPorId(id);
        return ResponseEntity.ok(evento);
    }

    // PUT /eventos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> atualizarEvento(@PathVariable Long id, @Valid @RequestBody EventoRequestDTO dto) {
        EventoResponseDTO eventoAtualizado = eventoService.atualizarEvento(id, dto);
        return ResponseEntity.ok(eventoAtualizado);
    }

    // DELETE /eventos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirEvento(@PathVariable Long id) {
        eventoService.excluirEvento(id);
        return ResponseEntity.noContent().build();
    }

    // POST /eventos/{eventoId}/participantes/{participanteId}
    @PostMapping("/{eventoId}/participantes/{participanteId}")
    public ResponseEntity<EventoResponseDTO> adicionarParticipante(
            @PathVariable Long eventoId,
            @PathVariable Long participanteId) {

        EventoResponseDTO eventoAtualizado = eventoService.adicionarParticipante(eventoId, participanteId);
        return ResponseEntity.ok(eventoAtualizado);
    }

    // DELETE /eventos/{eventoId}/participantes/{participanteId}
    @DeleteMapping("/{eventoId}/participantes/{participanteId}")
    public ResponseEntity<Void> removerParticipante(
            @PathVariable Long eventoId,
            @PathVariable Long participanteId) {

        eventoService.removerParticipante(eventoId, participanteId);
        return ResponseEntity.noContent().build();
    }
}
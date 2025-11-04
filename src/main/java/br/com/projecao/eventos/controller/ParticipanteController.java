package br.com.projecao.eventos.controller;

import br.com.projecao.eventos.dto.ParticipanteDTO;
import br.com.projecao.eventos.service.ParticipanteService; // Importe o service
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participantes")
public class ParticipanteController {

    @Autowired
    private ParticipanteService participanteService; // Agora ele só referencia

    // Endpoint POST /participantes
    @PostMapping
    public ResponseEntity<ParticipanteDTO> cadastrarParticipante(@Valid @RequestBody ParticipanteDTO dto) {
        ParticipanteDTO salvo = participanteService.cadastrarParticipante(dto);
        return new ResponseEntity<>(salvo, HttpStatus.CREATED);
    }

    // Endpoint GET /participantes
    @GetMapping
    public ResponseEntity<List<ParticipanteDTO>> listarParticipantes() {
        List<ParticipanteDTO> lista = participanteService.listarParticipantes();
        return ResponseEntity.ok(lista);
    }
}

// ===================================================================
// CERTIFIQUE-SE DE QUE A CLASSE "ParticipanteService" NÃO ESTÁ AQUI
// ===================================================================
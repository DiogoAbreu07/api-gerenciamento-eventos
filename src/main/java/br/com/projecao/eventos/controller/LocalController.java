package br.com.projecao.eventos.controller;

import br.com.projecao.eventos.dto.LocalDTO;
import br.com.projecao.eventos.service.LocalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locais")
public class LocalController {

    @Autowired
    private LocalService localService;

    // Endpoint POST /locais
    @PostMapping
    public ResponseEntity<LocalDTO> cadastrarLocal(@Valid @RequestBody LocalDTO dto) {
        LocalDTO localSalvo = localService.cadastrarLocal(dto);
        return new ResponseEntity<>(localSalvo, HttpStatus.CREATED);
    }

    // Endpoint GET /locais
    @GetMapping
    public ResponseEntity<List<LocalDTO>> listarLocais() {
        List<LocalDTO> locais = localService.listarLocais();
        return ResponseEntity.ok(locais);
    }
}
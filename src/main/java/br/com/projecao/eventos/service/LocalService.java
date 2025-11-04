package br.com.projecao.eventos.service;

import br.com.projecao.eventos.dto.LocalDTO;
import br.com.projecao.eventos.mapper.LocalMapper;
import br.com.projecao.eventos.model.Local;
import br.com.projecao.eventos.repository.LocalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocalService {

    @Autowired
    private LocalRepository localRepository;

    // Lógica para POST /locais
    public LocalDTO cadastrarLocal(LocalDTO dto) {
        // 1. Converte DTO para Entidade
        Local local = LocalMapper.toEntity(dto);

        // 2. Salva no banco
        Local localSalvo = localRepository.save(local);

        // 3. Converte Entidade salva para DTO e retorna
        return LocalMapper.toDTO(localSalvo);
    }

    // Lógica para GET /locais
    public List<LocalDTO> listarLocais() {
        return localRepository.findAll()
                .stream()
                .map(LocalMapper::toDTO) // Converte cada Local para LocalDTO
                .collect(Collectors.toList());
    }
}
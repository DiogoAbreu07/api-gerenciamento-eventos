package br.com.projecao.eventos.mapper;

import br.com.projecao.eventos.dto.LocalDTO;
import br.com.projecao.eventos.model.Local;

public class LocalMapper {

    public static LocalDTO toDTO(Local local) {
        return new LocalDTO(
                local.getId(),
                local.getNome(),
                local.getEndereco(),
                local.getCapacidade()
        );
    }

    public static Local toEntity(LocalDTO dto) {
        Local local = new Local();
        local.setId(dto.id());
        local.setNome(dto.nome());
        local.setEndereco(dto.endereco());
        local.setCapacidade(dto.capacidade());
        return local;
    }
}
package br.com.projecao.eventos.repository;

import br.com.projecao.eventos.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
    // Método customizado para buscar por email
    Optional<Participante> findByEmail(String email);
}
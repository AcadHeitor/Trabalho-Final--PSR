package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

interface JogoPlataformaJpaRepository extends JpaRepository<JogoPlataformaEntity, Integer> {
    Optional<JogoPlataformaEntity> findByJogoIdAndPlataformaId(Integer jogoId, Integer plataformaId);
}

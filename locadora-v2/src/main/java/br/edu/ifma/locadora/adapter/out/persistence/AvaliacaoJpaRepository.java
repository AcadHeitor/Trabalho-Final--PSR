package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

interface AvaliacaoJpaRepository extends JpaRepository<AvaliacaoEntity, Integer> {
    List<AvaliacaoEntity> findByJogoId(Integer jogoId);
}

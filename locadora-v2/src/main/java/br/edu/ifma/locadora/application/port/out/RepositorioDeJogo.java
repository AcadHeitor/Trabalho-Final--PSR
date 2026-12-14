package br.edu.ifma.locadora.application.port.out;

import br.edu.ifma.locadora.domain.JogoPlataforma;
import java.util.Optional;

public interface RepositorioDeJogo {
    Optional<JogoPlataforma> buscarPorJogoEPlataforma(Integer jogoId, Integer plataformaId);
}

package br.edu.ifma.locadora.application.port.out;

import br.edu.ifma.locadora.domain.Locacao;
import java.util.Optional;

public interface RepositorioDeLocacao {
    Locacao salvar(Locacao locacao);
    Optional<Locacao> buscarPorId(Integer id);
}

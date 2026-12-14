package br.edu.ifma.locadora.application.port.out;

import br.edu.ifma.locadora.domain.Cliente;
import java.util.Optional;

public interface RepositorioDeCliente {
    Optional<Cliente> buscarClientePorId(Integer id);
}

package br.edu.ifma.locadora.application.port.out;

import br.edu.ifma.locadora.domain.*;
import java.util.List;

public interface RepositorioDeComunidade {
    List<JogoPlataforma> listarCatalogo();
    List<Locacao> listarLocacoes();
    Avaliacao salvar(Avaliacao avaliacao);
    List<Avaliacao> avaliacoesDoJogo(Integer jogoId);
    Reserva salvar(Reserva reserva);
}

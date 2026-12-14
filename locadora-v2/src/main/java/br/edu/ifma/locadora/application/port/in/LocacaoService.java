package br.edu.ifma.locadora.application.port.in;

import java.math.BigDecimal;
import br.edu.ifma.locadora.domain.Locacao;

public interface LocacaoService {
    Locacao criarLocacao(Integer clienteId);
    Locacao adicionarJogoALocacao(Integer locacaoId, Integer jogoId, Integer plataformaId, int dias, int quantidade);
    BigDecimal calcularCustoTotal(Integer locacaoId);
}

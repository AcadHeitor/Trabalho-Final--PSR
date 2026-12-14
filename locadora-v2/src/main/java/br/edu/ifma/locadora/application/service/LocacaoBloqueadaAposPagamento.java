package br.edu.ifma.locadora.application.service;

import java.math.BigDecimal;
import br.edu.ifma.locadora.domain.Locacao;
import br.edu.ifma.locadora.application.port.in.*;
import br.edu.ifma.locadora.application.port.out.*;

/** Padrão Decorator: acrescenta uma regra sem alterar o ServicoDeLocacao. */
public class LocacaoBloqueadaAposPagamento implements LocacaoService {
    private final LocacaoService base;
    private final RepositorioDePagamento pagamentos;

    public LocacaoBloqueadaAposPagamento(LocacaoService base, RepositorioDePagamento pagamentos) {
        this.base = base;
        this.pagamentos = pagamentos;
    }

    @Override
    public Locacao criarLocacao(Integer clienteId) { return base.criarLocacao(clienteId); }

    @Override
    public Locacao adicionarJogoALocacao(Integer locacaoId, Integer jogoId, Integer plataformaId,
                                         int dias, int quantidade) {
        if (pagamentos.estaPaga(locacaoId)) throw new IllegalStateException("Locação já paga");
        return base.adicionarJogoALocacao(locacaoId, jogoId, plataformaId, dias, quantidade);
    }

    @Override
    public BigDecimal calcularCustoTotal(Integer locacaoId) { return base.calcularCustoTotal(locacaoId); }
}

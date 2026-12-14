package br.edu.ifma.locadora.application.service;

import java.math.BigDecimal;
import java.util.List;
import br.edu.ifma.locadora.application.port.in.*;
import br.edu.ifma.locadora.application.port.out.*;

public class ServicoDePagamento implements PagamentoService {
    private final LocacaoService locacoes;
    private final RepositorioDePagamento pagamentos;
    private final GatewayDePagamento gateway;
    private final List<ObservadorDePagamento> observadores;

    public ServicoDePagamento(LocacaoService locacoes, RepositorioDePagamento pagamentos,
                              GatewayDePagamento gateway, List<ObservadorDePagamento> observadores) {
        this.locacoes = locacoes;
        this.pagamentos = pagamentos;
        this.gateway = gateway;
        this.observadores = observadores;
    }

    @Override
    public BigDecimal pagar(Integer locacaoId) {
        var total = locacoes.calcularCustoTotal(locacaoId);
        if (total.signum() == 0) throw new IllegalStateException("Locação sem itens");
        if (pagamentos.estaPaga(locacaoId)) throw new IllegalStateException("Locação já paga");
        if (!gateway.cobrar(locacaoId, total)) throw new IllegalStateException("Pagamento recusado");
        pagamentos.registrar(locacaoId, total);
        observadores.forEach(o -> o.aoPagar(locacaoId, total));
        return total;
    }
}

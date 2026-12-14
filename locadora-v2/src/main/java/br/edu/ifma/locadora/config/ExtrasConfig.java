package br.edu.ifma.locadora.config;

import br.edu.ifma.locadora.application.port.in.*;
import br.edu.ifma.locadora.application.port.out.*;
import br.edu.ifma.locadora.application.service.*;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExtrasConfig {
    @Bean
    ObservadorDePagamento avisoDePagamento(Notificador notificador) {
        return (id, valor) -> notificador.notificar("cliente da locação " + id, "Pagamento confirmado: R$ " + valor);
    }

    @Bean
    PagamentoService pagamentoService(LocacaoService locacoes, RepositorioDePagamento pagamentos,
                                      GatewayDePagamento gateway, List<ObservadorDePagamento> observadores) {
        return new ServicoDePagamento(locacoes, pagamentos, gateway, observadores);
    }

    @Bean
    ComunidadeService comunidadeService(RepositorioDeComunidade repo, RepositorioDeCliente clientes,
                                        RepositorioDeLocacao locacoes, Notificador notificador, RedeSocial rede) {
        return new ServicoDeComunidade(repo, clientes, locacoes, notificador, rede);
    }
}

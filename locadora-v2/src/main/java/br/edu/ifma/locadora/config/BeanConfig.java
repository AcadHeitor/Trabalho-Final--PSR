package br.edu.ifma.locadora.config;

import br.edu.ifma.locadora.application.port.out.RepositorioDePagamento;
import br.edu.ifma.locadora.application.service.LocacaoBloqueadaAposPagamento;
import br.edu.ifma.locadora.domain.CalculoDePreco;
import br.edu.ifma.locadora.domain.CalculoPorDiaria;
import br.edu.ifma.locadora.application.port.in.LocacaoService;
import br.edu.ifma.locadora.application.port.out.RepositorioDeCliente;
import br.edu.ifma.locadora.application.port.out.RepositorioDeJogo;
import br.edu.ifma.locadora.application.port.out.RepositorioDeLocacao;
import br.edu.ifma.locadora.application.service.ServicoDeLocacao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    CalculoDePreco calculoDePreco() { return new CalculoPorDiaria(); }

    @Bean
    LocacaoService locacaoService(RepositorioDeLocacao locacoes, RepositorioDeJogo jogos,
                                  RepositorioDeCliente clientes, CalculoDePreco calculo,
                                  RepositorioDePagamento pagamentos) {
        return new LocacaoBloqueadaAposPagamento(
                new ServicoDeLocacao(locacoes, jogos, clientes, calculo), pagamentos);
    }
}

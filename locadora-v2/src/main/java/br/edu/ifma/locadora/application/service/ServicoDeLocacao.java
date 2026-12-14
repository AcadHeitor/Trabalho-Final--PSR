package br.edu.ifma.locadora.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import br.edu.ifma.locadora.domain.CalculoDePreco;
import br.edu.ifma.locadora.domain.ItemLocacao;
import br.edu.ifma.locadora.domain.Locacao;
import br.edu.ifma.locadora.application.port.in.LocacaoService;
import br.edu.ifma.locadora.application.port.out.RepositorioDeCliente;
import br.edu.ifma.locadora.application.port.out.RepositorioDeJogo;
import br.edu.ifma.locadora.application.port.out.RepositorioDeLocacao;

public class ServicoDeLocacao implements LocacaoService {
    private final RepositorioDeLocacao locacoes;
    private final RepositorioDeJogo jogos;
    private final RepositorioDeCliente clientes;
    private final CalculoDePreco calculo;

    public ServicoDeLocacao(RepositorioDeLocacao locacoes, RepositorioDeJogo jogos,
                            RepositorioDeCliente clientes, CalculoDePreco calculo) {
        this.locacoes = locacoes;
        this.jogos = jogos;
        this.clientes = clientes;
        this.calculo = calculo;
    }

    @Override
    public Locacao criarLocacao(Integer clienteId) {
        var cliente = clientes.buscarClientePorId(clienteId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado"));
        return locacoes.salvar(new Locacao(null, LocalDate.now(), cliente, List.of()));
    }

    @Override
    public Locacao adicionarJogoALocacao(Integer locacaoId, Integer jogoId, Integer plataformaId,
                                         int dias, int quantidade) {
        var locacao = buscar(locacaoId);
        var jogo = jogos.buscarPorJogoEPlataforma(jogoId, plataformaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Jogo não disponível nesta plataforma"));
        locacao.adicionarItem(new ItemLocacao(jogo, dias, quantidade));
        return locacoes.salvar(locacao);
    }

    @Override
    public BigDecimal calcularCustoTotal(Integer locacaoId) {
        return buscar(locacaoId).calcularCustoTotal(calculo);
    }

    private Locacao buscar(Integer id) {
        return locacoes.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Locação não encontrada"));
    }
}

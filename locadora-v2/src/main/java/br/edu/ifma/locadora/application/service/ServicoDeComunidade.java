package br.edu.ifma.locadora.application.service;

import br.edu.ifma.locadora.domain.*;
import br.edu.ifma.locadora.application.port.in.*;
import br.edu.ifma.locadora.application.port.out.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class ServicoDeComunidade implements ComunidadeService {
    private final RepositorioDeComunidade repo;
    private final RepositorioDeCliente clientes;
    private final RepositorioDeLocacao locacoes;
    private final Notificador notificador;
    private final RedeSocial rede;

    public ServicoDeComunidade(RepositorioDeComunidade repo, RepositorioDeCliente clientes,
                               RepositorioDeLocacao locacoes, Notificador notificador, RedeSocial rede) {
        this.repo = repo;
        this.clientes = clientes;
        this.locacoes = locacoes;
        this.notificador = notificador;
        this.rede = rede;
    }

    public List<JogoPlataforma> consultarCatalogo() { return repo.listarCatalogo(); }

    public Avaliacao avaliar(Avaliacao a) {
        exigirCliente(a.clienteId());
        boolean alugou = repo.listarLocacoes().stream()
                .filter(l -> l.getCliente().id().equals(a.clienteId()))
                .flatMap(l -> l.getItens().stream())
                .anyMatch(i -> i.jogoPlataforma().jogo().id().equals(a.jogoId()));
        if (!alugou) throw new IllegalStateException("Só é possível avaliar jogos já locados");
        return repo.salvar(a);
    }

    public List<Avaliacao> avaliacoesDoJogo(Integer jogoId) { return repo.avaliacoesDoJogo(jogoId); }

    public Reserva reservar(Reserva r) {
        exigirCliente(r.clienteId());
        boolean existe = repo.listarCatalogo().stream().anyMatch(jp ->
                jp.jogo().id().equals(r.jogoId()) && jp.plataforma().id().equals(r.plataformaId()));
        if (!existe) throw new RecursoNaoEncontradoException("Jogo não disponível nesta plataforma");
        return repo.salvar(r);
    }

    public String compartilhar(Integer locacaoId) {
        var locacao = locacoes.buscarPorId(locacaoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Locação não encontrada"));
        var titulos = locacao.getItens().stream()
                .map(i -> i.jogoPlataforma().jogo().titulo()).collect(Collectors.joining(", "));
        if (titulos.isEmpty()) throw new IllegalStateException("Locação sem itens");
        return rede.publicar("Aluguei na locadora: " + titulos);
    }

    public List<String> enviarLembretes(int diasDeAntecedencia, Idioma idioma) {
        var limite = LocalDate.now().plusDays(diasDeAntecedencia);
        var enviados = new ArrayList<String>();
        for (var l : repo.listarLocacoes()) {
            for (var i : l.getItens()) {
                var vencimento = l.getData().plusDays(i.dias());
                if (vencimento.isAfter(limite)) continue;
                var texto = idioma.lembrete(l.getCliente().nome(), i.jogoPlataforma().jogo().titulo(), vencimento);
                notificador.notificar(l.getCliente().email(), texto);
                enviados.add(texto);
            }
        }
        return enviados;
    }

    private void exigirCliente(Integer id) {
        clientes.buscarClientePorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado"));
    }
}

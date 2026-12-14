package br.edu.ifma.locadora.adapter.out.persistence;

import br.edu.ifma.locadora.domain.*;
import br.edu.ifma.locadora.application.port.out.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class ComunidadeAdapter implements RepositorioDeComunidade, RepositorioDePagamento {
    private final AvaliacaoJpaRepository avaliacoes;
    private final ReservaJpaRepository reservas;
    private final PagamentoJpaRepository pagamentos;
    private final JogoPlataformaJpaRepository catalogo;
    private final LocacaoJpaRepository locacoes;
    private final RepositorioDeLocacao repositorioDeLocacao;

    ComunidadeAdapter(AvaliacaoJpaRepository avaliacoes, ReservaJpaRepository reservas,
                      PagamentoJpaRepository pagamentos, JogoPlataformaJpaRepository catalogo,
                      LocacaoJpaRepository locacoes, RepositorioDeLocacao repositorioDeLocacao) {
        this.avaliacoes = avaliacoes;
        this.reservas = reservas;
        this.pagamentos = pagamentos;
        this.catalogo = catalogo;
        this.locacoes = locacoes;
        this.repositorioDeLocacao = repositorioDeLocacao;
    }

    public List<JogoPlataforma> listarCatalogo() {
        return catalogo.findAll().stream().map(e -> new JogoPlataforma(e.id, new Jogo(e.jogo.id, e.jogo.titulo),
                new Plataforma(e.plataforma.id, e.plataforma.nome), e.precoDiario)).toList();
    }

    public List<Locacao> listarLocacoes() {
        return locacoes.findAll().stream()
                .map(e -> repositorioDeLocacao.buscarPorId(e.id).orElseThrow()).toList();
    }

    public Avaliacao salvar(Avaliacao a) {
        var e = new AvaliacaoEntity();
        e.jogoId = a.jogoId(); e.clienteId = a.clienteId(); e.nota = a.nota(); e.comentario = a.comentario();
        avaliacoes.save(e);
        return a;
    }

    public List<Avaliacao> avaliacoesDoJogo(Integer jogoId) {
        return avaliacoes.findByJogoId(jogoId).stream()
                .map(e -> new Avaliacao(e.jogoId, e.clienteId, e.nota, e.comentario)).toList();
    }

    public Reserva salvar(Reserva r) {
        var e = new ReservaEntity();
        e.clienteId = r.clienteId(); e.jogoId = r.jogoId(); e.plataformaId = r.plataformaId(); e.data = r.data();
        reservas.save(e);
        return new Reserva(e.id, e.clienteId, e.jogoId, e.plataformaId, e.data);
    }

    public boolean estaPaga(Integer locacaoId) { return pagamentos.existsById(locacaoId); }

    public void registrar(Integer locacaoId, BigDecimal valor) {
        var e = new PagamentoEntity();
        e.locacaoId = locacaoId; e.valor = valor;
        pagamentos.save(e);
    }
}

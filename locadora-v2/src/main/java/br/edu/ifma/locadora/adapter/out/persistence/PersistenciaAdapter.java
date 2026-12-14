package br.edu.ifma.locadora.adapter.out.persistence;

import br.edu.ifma.locadora.domain.Cliente;
import br.edu.ifma.locadora.domain.ItemLocacao;
import br.edu.ifma.locadora.domain.Jogo;
import br.edu.ifma.locadora.domain.JogoPlataforma;
import br.edu.ifma.locadora.domain.Locacao;
import br.edu.ifma.locadora.domain.Plataforma;
import br.edu.ifma.locadora.application.port.out.RepositorioDeCliente;
import br.edu.ifma.locadora.application.port.out.RepositorioDeJogo;
import br.edu.ifma.locadora.application.port.out.RepositorioDeLocacao;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Repository
@Transactional
public class PersistenciaAdapter implements RepositorioDeLocacao, RepositorioDeJogo, RepositorioDeCliente {
    private final LocacaoJpaRepository locacoes;
    private final ClienteJpaRepository clientes;
    private final JogoPlataformaJpaRepository jogos;

    PersistenciaAdapter(LocacaoJpaRepository locacoes, ClienteJpaRepository clientes,
                        JogoPlataformaJpaRepository jogos) {
        this.locacoes = locacoes;
        this.clientes = clientes;
        this.jogos = jogos;
    }

    @Override
    public Locacao salvar(Locacao locacao) {
        var e = locacao.getId() == null ? new LocacaoEntity()
                : locacoes.findById(locacao.getId()).orElseThrow();
        e.data = locacao.getData();
        e.cliente = clientes.findById(locacao.getCliente().id()).orElseThrow();
        e.itens.clear();
        for (var item : locacao.getItens()) {
            var i = new ItemLocacaoEmbeddable();
            i.jogoPlataforma = jogos.findById(item.jogoPlataforma().id()).orElseThrow();
            i.dias = item.dias();
            i.quantidade = item.quantidade();
            e.itens.add(i);
        }
        return paraDominio(locacoes.save(e));
    }

    @Override
    public Optional<Locacao> buscarPorId(Integer id) {
        return locacoes.findById(id).map(this::paraDominio);
    }

    @Override
    public Optional<JogoPlataforma> buscarPorJogoEPlataforma(Integer jogoId, Integer plataformaId) {
        return jogos.findByJogoIdAndPlataformaId(jogoId, plataformaId).map(this::paraDominio);
    }

    @Override
    public Optional<Cliente> buscarClientePorId(Integer id) {
        return clientes.findById(id).map(this::paraDominio);
    }

    private Locacao paraDominio(LocacaoEntity e) {
        var itens = e.itens.stream()
                .map(i -> new ItemLocacao(paraDominio(i.jogoPlataforma), i.dias, i.quantidade))
                .toList();
        return new Locacao(e.id, e.data, paraDominio(e.cliente), itens);
    }

    private JogoPlataforma paraDominio(JogoPlataformaEntity e) {
        return new JogoPlataforma(e.id, new Jogo(e.jogo.id, e.jogo.titulo),
                new Plataforma(e.plataforma.id, e.plataforma.nome), e.precoDiario);
    }

    private Cliente paraDominio(ClienteEntity e) {
        return new Cliente(e.id, e.nome, e.email, e.telefone, e.senha);
    }
}

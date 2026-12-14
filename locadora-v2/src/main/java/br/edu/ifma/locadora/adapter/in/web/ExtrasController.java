package br.edu.ifma.locadora.adapter.in.web;

import br.edu.ifma.locadora.domain.*;
import br.edu.ifma.locadora.application.port.in.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import org.springframework.web.bind.annotation.*;

@RestController
public class ExtrasController {
    private final ComunidadeService comunidade;
    private final PagamentoService pagamento;
    private final LocacaoService locacao;

    public ExtrasController(ComunidadeService comunidade, PagamentoService pagamento, LocacaoService locacao) {
        this.comunidade = comunidade;
        this.pagamento = pagamento;
        this.locacao = locacao;
    }

    record NovaAvaliacao(@NotNull Integer clienteId, @NotNull Integer nota, String comentario) {}
    record NovaReserva(@NotNull Integer clienteId, @NotNull Integer jogoId, @NotNull Integer plataformaId,
                       @NotNull @FutureOrPresent LocalDate data) {}

    @GetMapping("/jogos")
    List<JogoPlataforma> catalogo() { return comunidade.consultarCatalogo(); }

    @PostMapping("/reservas")
    Reserva reservar(@Valid @RequestBody NovaReserva r) {
        return comunidade.reservar(new Reserva(null, r.clienteId(), r.jogoId(), r.plataformaId(), r.data()));
    }

    @PostMapping("/locacoes/{id}/pagamento")
    Map<String, Object> pagar(@PathVariable("id") Integer id) {
        return Map.of("locacaoId", id, "valorPago", pagamento.pagar(id));
    }

    @PostMapping("/jogos/{id}/avaliacoes")
    Avaliacao avaliar(@PathVariable("id") Integer id, @Valid @RequestBody NovaAvaliacao a) {
        return comunidade.avaliar(new Avaliacao(id, a.clienteId(), a.nota(), a.comentario()));
    }

    @GetMapping("/jogos/{id}/avaliacoes")
    List<Avaliacao> avaliacoes(@PathVariable("id") Integer id) { return comunidade.avaliacoesDoJogo(id); }

    @PostMapping("/locacoes/{id}/compartilhamento")
    Map<String, String> compartilhar(@PathVariable("id") Integer id) {
        return Map.of("resultado", comunidade.compartilhar(id));
    }

    @PostMapping("/lembretes")
    List<String> lembretes(@RequestParam(name = "dias", defaultValue = "1") int dias,
                           @RequestParam(name = "idioma", defaultValue = "PT") Idioma idioma) {
        return comunidade.enviarLembretes(dias, idioma);
    }

    @GetMapping("/locacoes/{id}/total-convertido")
    Map<String, Object> converter(@PathVariable("id") Integer id, @RequestParam("moeda") Moeda moeda) {
        return Map.of("moeda", moeda, "total", moeda.converter(locacao.calcularCustoTotal(id)));
    }
}

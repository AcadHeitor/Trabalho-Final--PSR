package br.edu.ifma.locadora.adapter.in.web;

import br.edu.ifma.locadora.application.port.in.LocacaoService;
import br.edu.ifma.locadora.application.service.RecursoNaoEncontradoException;
import br.edu.ifma.locadora.domain.Locacao;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {
    private final LocacaoService service;

    public LocacaoController(LocacaoService service) { this.service = service; }

    record NovaLocacao(@NotNull Integer clienteId) {}
    record NovoItem(@NotNull Integer jogoId, @NotNull Integer plataformaId,
                    @NotNull @Positive Integer dias, @NotNull @Positive Integer quantidade) {}
    record Item(String jogo, String plataforma, BigDecimal precoDiario, int dias, int quantidade) {}
    record Resposta(Integer id, LocalDate data, String cliente, List<Item> itens) {}
    record Total(Integer locacaoId, BigDecimal total) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Resposta criar(@Valid @RequestBody NovaLocacao req) {
        return resposta(service.criarLocacao(req.clienteId()));
    }

    @PostMapping("/{id}/jogos")
    Resposta adicionar(@PathVariable("id") Integer id, @Valid @RequestBody NovoItem req) {
        return resposta(service.adicionarJogoALocacao(id, req.jogoId(), req.plataformaId(),
                req.dias(), req.quantidade()));
    }

    @GetMapping("/{id}/total")
    Total total(@PathVariable("id") Integer id) {
        return new Total(id, service.calcularCustoTotal(id));
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    ProblemDetail naoEncontrado(RecursoNaoEncontradoException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    private Resposta resposta(Locacao l) {
        var itens = l.getItens().stream().map(i -> new Item(
                i.jogoPlataforma().jogo().titulo(), i.jogoPlataforma().plataforma().nome(),
                i.jogoPlataforma().precoDiario(), i.dias(), i.quantidade())).toList();
        return new Resposta(l.getId(), l.getData(), l.getCliente().nome(), itens);
    }
}

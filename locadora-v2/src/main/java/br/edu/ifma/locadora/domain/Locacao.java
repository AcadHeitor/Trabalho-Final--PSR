package br.edu.ifma.locadora.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Locacao {
    private final Integer id;
    private final LocalDate data;
    private final Cliente cliente;
    private final List<ItemLocacao> itens;

    public Locacao(Integer id, LocalDate data, Cliente cliente, List<ItemLocacao> itens) {
        this.id = id;
        this.data = data;
        this.cliente = cliente;
        this.itens = new ArrayList<>(itens);
    }

    public void adicionarItem(ItemLocacao item) { itens.add(item); }

    public BigDecimal calcularCustoTotal(CalculoDePreco calculo) {
        return itens.stream().map(calculo::calcular).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Integer getId() { return id; }
    public LocalDate getData() { return data; }
    public Cliente getCliente() { return cliente; }
    public List<ItemLocacao> getItens() { return List.copyOf(itens); }
}

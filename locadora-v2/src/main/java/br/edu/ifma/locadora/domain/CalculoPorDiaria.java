package br.edu.ifma.locadora.domain;

import java.math.BigDecimal;

public class CalculoPorDiaria implements CalculoDePreco {
    @Override
    public BigDecimal calcular(ItemLocacao item) {
        return item.jogoPlataforma().precoDiario()
                .multiply(BigDecimal.valueOf((long) item.dias() * item.quantidade()));
    }
}

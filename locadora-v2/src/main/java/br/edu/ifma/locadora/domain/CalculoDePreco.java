package br.edu.ifma.locadora.domain;

import java.math.BigDecimal;

/** Padrão Strategy: cada política de preço é uma implementação. */
public interface CalculoDePreco {
    BigDecimal calcular(ItemLocacao item);
}

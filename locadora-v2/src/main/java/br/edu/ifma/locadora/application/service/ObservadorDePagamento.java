package br.edu.ifma.locadora.application.service;

import java.math.BigDecimal;

/** Padrão Observer: reage quando um pagamento é confirmado. */
public interface ObservadorDePagamento {
    void aoPagar(Integer locacaoId, BigDecimal valor);
}

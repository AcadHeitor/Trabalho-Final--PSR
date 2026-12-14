package br.edu.ifma.locadora.application.port.out;

import java.math.BigDecimal;

public interface RepositorioDePagamento {
    boolean estaPaga(Integer locacaoId);
    void registrar(Integer locacaoId, BigDecimal valor);
}

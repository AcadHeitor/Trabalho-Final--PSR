package br.edu.ifma.locadora.application.port.in;

import java.math.BigDecimal;

public interface PagamentoService {
    BigDecimal pagar(Integer locacaoId);
}

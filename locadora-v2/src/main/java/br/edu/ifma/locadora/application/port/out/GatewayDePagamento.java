package br.edu.ifma.locadora.application.port.out;

import java.math.BigDecimal;

public interface GatewayDePagamento {
    boolean cobrar(Integer locacaoId, BigDecimal valor);
}

package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name = "pagamento")
class PagamentoEntity { @Id Integer locacaoId; BigDecimal valor; }

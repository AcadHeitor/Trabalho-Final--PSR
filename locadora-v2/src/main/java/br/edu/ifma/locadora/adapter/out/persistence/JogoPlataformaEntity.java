package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name = "jogo_plataforma")
class JogoPlataformaEntity {
    @Id Integer id;
    @ManyToOne JogoEntity jogo;
    @ManyToOne PlataformaEntity plataforma;
    BigDecimal precoDiario;
}

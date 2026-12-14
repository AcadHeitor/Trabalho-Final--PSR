package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name = "reserva")
class ReservaEntity { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer id; Integer clienteId; Integer jogoId; Integer plataformaId; @Column(name = "data_reserva") LocalDate data; }

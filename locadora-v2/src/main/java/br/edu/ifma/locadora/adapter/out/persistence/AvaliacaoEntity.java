package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;

@Entity @Table(name = "avaliacao")
class AvaliacaoEntity { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer id; Integer jogoId; Integer clienteId; int nota; String comentario; }

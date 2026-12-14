package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;

@Entity @Table(name = "jogo")
class JogoEntity { @Id Integer id; String titulo; }

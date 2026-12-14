package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;

@Entity @Table(name = "plataforma")
class PlataformaEntity { @Id Integer id; String nome; }

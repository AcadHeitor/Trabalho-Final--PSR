package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;

@Entity @Table(name = "cliente")
class ClienteEntity { @Id Integer id; String nome; String email; String telefone; String senha; }

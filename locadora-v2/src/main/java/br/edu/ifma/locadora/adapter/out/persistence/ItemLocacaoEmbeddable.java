package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;

@Embeddable
class ItemLocacaoEmbeddable {
    @ManyToOne JogoPlataformaEntity jogoPlataforma;
    int dias;
    int quantidade;
}

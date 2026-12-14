package br.edu.ifma.locadora.adapter.out.persistence;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "locacao")
class LocacaoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer id;
    @Column(name = "data_locacao") LocalDate data;
    @ManyToOne ClienteEntity cliente;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "item_locacao", joinColumns = @JoinColumn(name = "locacao_id"))
    List<ItemLocacaoEmbeddable> itens = new ArrayList<>();
}

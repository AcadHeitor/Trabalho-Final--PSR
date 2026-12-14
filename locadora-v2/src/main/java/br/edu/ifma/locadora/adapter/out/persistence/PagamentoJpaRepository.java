package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface PagamentoJpaRepository extends JpaRepository<PagamentoEntity, Integer> {}

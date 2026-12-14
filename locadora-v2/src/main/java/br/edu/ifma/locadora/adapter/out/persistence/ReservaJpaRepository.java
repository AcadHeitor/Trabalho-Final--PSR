package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface ReservaJpaRepository extends JpaRepository<ReservaEntity, Integer> {}

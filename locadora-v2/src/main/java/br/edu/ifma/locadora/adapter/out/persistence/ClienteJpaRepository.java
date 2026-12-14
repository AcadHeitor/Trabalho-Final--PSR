package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Integer> {}

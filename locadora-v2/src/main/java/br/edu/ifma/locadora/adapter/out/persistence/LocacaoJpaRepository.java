package br.edu.ifma.locadora.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface LocacaoJpaRepository extends JpaRepository<LocacaoEntity, Integer> {}

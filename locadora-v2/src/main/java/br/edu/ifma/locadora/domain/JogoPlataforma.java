package br.edu.ifma.locadora.domain;

import java.math.BigDecimal;

public record JogoPlataforma(Integer id, Jogo jogo, Plataforma plataforma, BigDecimal precoDiario) {}

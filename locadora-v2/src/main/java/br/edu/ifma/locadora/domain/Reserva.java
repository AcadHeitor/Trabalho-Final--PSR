package br.edu.ifma.locadora.domain;

import java.time.LocalDate;

public record Reserva(Integer id, Integer clienteId, Integer jogoId, Integer plataformaId, LocalDate data) {}

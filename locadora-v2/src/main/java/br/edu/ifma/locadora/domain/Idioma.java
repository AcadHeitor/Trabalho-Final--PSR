package br.edu.ifma.locadora.domain;

import java.time.LocalDate;

public enum Idioma {
    PT("Olá %s, devolva %s até %s."),
    EN("Hi %s, please return %s by %s."),
    ES("Hola %s, devuelve %s antes del %s.");
    private final String lembrete;
    Idioma(String lembrete) { this.lembrete = lembrete; }
    public String lembrete(String cliente, String jogo, LocalDate data) { return lembrete.formatted(cliente, jogo, data); }
}

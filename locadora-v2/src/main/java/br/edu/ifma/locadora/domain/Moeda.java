package br.edu.ifma.locadora.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Cotações fixas, apenas para demonstração. */
public enum Moeda {
    BRL("1.00"), USD("0.20"), EUR("0.17");
    private final BigDecimal taxa;
    Moeda(String taxa) { this.taxa = new BigDecimal(taxa); }
    public BigDecimal converter(BigDecimal reais) { return reais.multiply(taxa).setScale(2, RoundingMode.HALF_UP); }
}

package br.edu.ifma.locadora.domain;


public record ItemLocacao(JogoPlataforma jogoPlataforma, int dias, int quantidade) {
    public ItemLocacao {
        if (dias <= 0 || quantidade <= 0)
            throw new IllegalArgumentException("Dias e quantidade devem ser positivos");
    }
}

package br.edu.ifma.locadora.domain;


public record Avaliacao(Integer jogoId, Integer clienteId, int nota, String comentario) {
    public Avaliacao {
        if (nota < 1 || nota > 5) throw new IllegalArgumentException("Nota deve ser de 1 a 5");
    }
}

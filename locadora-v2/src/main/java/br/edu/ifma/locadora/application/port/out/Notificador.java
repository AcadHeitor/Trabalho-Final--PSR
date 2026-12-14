package br.edu.ifma.locadora.application.port.out;


public interface Notificador {
    void notificar(String destino, String mensagem);
}

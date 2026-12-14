package br.edu.ifma.locadora.adapter.out.simulado;

import br.edu.ifma.locadora.application.port.out.*;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

/** Simulações: trocar por integrações reais sem alterar o núcleo. */
@Component
public class AdaptadoresSimulados implements GatewayDePagamento, Notificador, RedeSocial {
    public boolean cobrar(Integer locacaoId, BigDecimal valor) { return true; }
    public void notificar(String destino, String mensagem) { System.out.println("[NOTIFICAÇÃO] " + destino + ": " + mensagem); }
    public String publicar(String texto) { return "[SIMULADO] Publicado: " + texto; }
}

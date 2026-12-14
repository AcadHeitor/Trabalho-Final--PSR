package br.edu.ifma.locadora.application.port.in;

import br.edu.ifma.locadora.domain.*;
import java.util.List;

public interface ComunidadeService {
    List<JogoPlataforma> consultarCatalogo();
    Avaliacao avaliar(Avaliacao avaliacao);
    List<Avaliacao> avaliacoesDoJogo(Integer jogoId);
    Reserva reservar(Reserva reserva);
    String compartilhar(Integer locacaoId);
    List<String> enviarLembretes(int diasDeAntecedencia, Idioma idioma);
}

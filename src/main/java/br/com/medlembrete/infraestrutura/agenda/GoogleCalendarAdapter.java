package br.com.medlembrete.infraestrutura.agenda;

import br.com.medlembrete.dominio.agenda.ServicoDeAgenda;
import br.com.medlembrete.dominio.lembrete.Lembrete;
import br.com.medlembrete.dominio.tratamento.Periodo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class GoogleCalendarAdapter implements ServicoDeAgenda {

    private final GoogleCalendarClient cliente;
    private final Map<String, String> idsPorTitulo = new ConcurrentHashMap<>();

    public GoogleCalendarAdapter(GoogleCalendarClient cliente) {
        this.cliente = cliente;
    }

    @Override
    public void criarLembrete(Lembrete lembrete) {
        String id = cliente.inserirEvento(traduzir(lembrete));
        idsPorTitulo.put(lembrete.titulo(), id);
    }

    @Override
    public void atualizarLembrete(Lembrete lembrete) {
        cliente.atualizarEvento(idExistente(lembrete), traduzir(lembrete));
    }

    @Override
    public void removerLembrete(Lembrete lembrete) {
        cliente.removerEvento(idsPorTitulo.remove(lembrete.titulo()));
    }

    private EventoGoogle traduzir(Lembrete lembrete) {
        Periodo periodo = lembrete.periodo();
        return new EventoGoogle(
                lembrete.titulo(),
                lembrete.descricao(),
                List.of(lembrete.recorrencia().rrule()),
                periodo.inicio(),
                periodo.fim().orElse(null));
    }

    private String idExistente(Lembrete lembrete) {
        return idsPorTitulo.get(lembrete.titulo());
    }
}

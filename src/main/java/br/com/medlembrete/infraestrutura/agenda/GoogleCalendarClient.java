package br.com.medlembrete.infraestrutura.agenda;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class GoogleCalendarClient {

    private static final Logger LOG = LoggerFactory.getLogger(GoogleCalendarClient.class);

    private final AtomicInteger sequencia = new AtomicInteger();

    public String inserirEvento(EventoGoogle evento) {
        String id = "gcal-" + sequencia.incrementAndGet();
        registrar("INSERT", id, evento);
        return id;
    }

    public void atualizarEvento(String id, EventoGoogle evento) {
        registrar("UPDATE", id, evento);
    }

    public void removerEvento(String id) {
        LOG.info("[Google Calendar] DELETE evento {}", id);
    }

    private void registrar(String operacao, String id, EventoGoogle evento) {
        LOG.info("[Google Calendar] {} evento {} | summary=\"{}\" | recurrence={}",
                operacao, id, evento.summary(), evento.recurrence());
    }
}

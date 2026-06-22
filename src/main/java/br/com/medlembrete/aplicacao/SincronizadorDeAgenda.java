package br.com.medlembrete.aplicacao;

import br.com.medlembrete.dominio.agenda.ServicoDeAgenda;
import br.com.medlembrete.dominio.evento.PosologiaAlterada;
import br.com.medlembrete.dominio.evento.TratamentoAtivado;
import br.com.medlembrete.dominio.evento.TratamentoEncerrado;
import br.com.medlembrete.dominio.evento.TratamentoPausado;
import br.com.medlembrete.dominio.lembrete.FabricaDeLembrete;
import br.com.medlembrete.dominio.lembrete.Lembrete;
import br.com.medlembrete.dominio.tratamento.Tratamento;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SincronizadorDeAgenda {

    private final ServicoDeAgenda agenda;
    private final FabricaDeLembrete fabrica;

    public SincronizadorDeAgenda(ServicoDeAgenda agenda, FabricaDeLembrete fabrica) {
        this.agenda = agenda;
        this.fabrica = fabrica;
    }

    @EventListener
    public void aoAtivar(TratamentoAtivado evento) {
        agenda.criarLembrete(lembreteDe(evento.tratamento()));
    }

    @EventListener
    public void aoAlterarPosologia(PosologiaAlterada evento) {
        agenda.atualizarLembrete(lembreteDe(evento.tratamento()));
    }

    @EventListener
    public void aoPausar(TratamentoPausado evento) {
        agenda.removerLembrete(lembreteDe(evento.tratamento()));
    }

    @EventListener
    public void aoEncerrar(TratamentoEncerrado evento) {
        agenda.removerLembrete(lembreteDe(evento.tratamento()));
    }

    private Lembrete lembreteDe(Tratamento tratamento) {
        return fabrica.criarParaTratamento(tratamento);
    }
}

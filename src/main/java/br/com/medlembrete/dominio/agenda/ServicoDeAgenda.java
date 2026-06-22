package br.com.medlembrete.dominio.agenda;

import br.com.medlembrete.dominio.lembrete.Lembrete;

public interface ServicoDeAgenda {

    void criarLembrete(Lembrete lembrete);

    void atualizarLembrete(Lembrete lembrete);

    void removerLembrete(Lembrete lembrete);
}

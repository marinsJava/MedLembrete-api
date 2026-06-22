package br.com.medlembrete.dominio.lembrete;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import br.com.medlembrete.dominio.tratamento.Tratamento;

public final class FabricaDeLembrete {

    public Lembrete criarParaTratamento(Tratamento tratamento) {
        return new Lembrete(
                tituloDe(tratamento),
                tratamento.posologia().descricao(),
                tratamento.periodo(),
                tratamento.posologia().regraDeRecorrencia());
    }

    private static String tituloDe(Tratamento tratamento) {
        Medicamento medicamento = tratamento.medicamento();
        return "Tomar " + medicamento.nomeComercial() + " (" + medicamento.dosagem() + ")";
    }
}

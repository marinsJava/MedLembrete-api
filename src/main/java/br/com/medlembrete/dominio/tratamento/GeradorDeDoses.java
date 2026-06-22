package br.com.medlembrete.dominio.tratamento;

import java.time.LocalDate;
import java.util.List;

public final class GeradorDeDoses {

    public List<Dose> dosesDoDia(Tratamento tratamento, LocalDate dia) {
        return tratamento.posologia().horariosDiarios().stream()
                .map(horario -> new Dose(tratamento.medicamento(), dia.atTime(horario)))
                .toList();
    }
}

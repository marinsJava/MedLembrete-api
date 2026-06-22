package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.tratamento.Periodo;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record PeriodoRequest(@NotNull LocalDate inicio, Integer duracaoEmDias) {

    public Periodo paraPeriodo() {
        return ehContinuo() ? Periodo.continuo(inicio) : Periodo.porDuracao(inicio, duracaoEmDias);
    }

    private boolean ehContinuo() {
        return duracaoEmDias == null;
    }
}

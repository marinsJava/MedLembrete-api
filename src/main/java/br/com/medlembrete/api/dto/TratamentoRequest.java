package br.com.medlembrete.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record TratamentoRequest(
        @NotNull Long medicamentoId,
        @NotNull @Valid PosologiaRequest posologia,
        @NotNull @Valid PeriodoRequest periodo) {
}

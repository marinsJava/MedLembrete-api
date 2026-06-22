package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.tratamento.Tratamento;
import java.time.LocalDate;

public record TratamentoResponse(Long id, MedicamentoResponse medicamento, String status,
                                 String posologia, LocalDate inicio, LocalDate fim, String recorrencia) {

    public static TratamentoResponse de(Tratamento tratamento) {
        return new TratamentoResponse(
                tratamento.id(),
                MedicamentoResponse.de(tratamento.medicamento()),
                tratamento.status().name(),
                tratamento.posologia().descricao(),
                tratamento.periodo().inicio(),
                tratamento.periodo().fim().orElse(null),
                tratamento.posologia().regraDeRecorrencia().rrule());
    }
}

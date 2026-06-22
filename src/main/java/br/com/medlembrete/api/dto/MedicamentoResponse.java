package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.medicamento.FormaFarmaceutica;
import br.com.medlembrete.dominio.medicamento.Medicamento;

public record MedicamentoResponse(Long id, String nomeComercial, String principioAtivo,
                                  String dosagem, FormaFarmaceutica forma) {

    public static MedicamentoResponse de(Medicamento medicamento) {
        return new MedicamentoResponse(
                medicamento.id(),
                medicamento.nomeComercial(),
                medicamento.principioAtivo().nome(),
                medicamento.dosagem().toString(),
                medicamento.forma());
    }
}

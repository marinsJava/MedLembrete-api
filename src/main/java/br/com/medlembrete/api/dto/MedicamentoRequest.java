package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.medicamento.Dosagem;
import br.com.medlembrete.dominio.medicamento.FormaFarmaceutica;
import br.com.medlembrete.dominio.medicamento.Medicamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MedicamentoRequest(
        @NotBlank String nomeComercial,
        @NotBlank String principioAtivo,
        @Positive double dosagemValor,
        @NotBlank String dosagemUnidade,
        @NotNull FormaFarmaceutica forma) {

    public Medicamento paraMedicamento() {
        return Medicamento.comNomeComercial(nomeComercial)
                .doPrincipioAtivo(principioAtivo)
                .naDosagem(new Dosagem(dosagemValor, dosagemUnidade))
                .naForma(forma)
                .construir();
    }
}

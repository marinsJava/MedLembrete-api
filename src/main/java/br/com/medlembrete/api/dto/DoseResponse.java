package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.tratamento.Dose;
import java.time.LocalDateTime;

public record DoseResponse(String medicamento, LocalDateTime horarioPrevisto) {

    public static DoseResponse de(Dose dose) {
        return new DoseResponse(dose.medicamento().nomeComercial(), dose.horarioPrevisto());
    }
}

package br.com.medlembrete.dominio.tratamento;

import br.com.medlembrete.dominio.medicamento.Medicamento;
import java.time.LocalDateTime;

public record Dose(Medicamento medicamento, LocalDateTime horarioPrevisto) {
}

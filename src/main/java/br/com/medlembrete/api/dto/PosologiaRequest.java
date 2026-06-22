package br.com.medlembrete.api.dto;

import br.com.medlembrete.dominio.posologia.TipoPosologia;
import jakarta.validation.constraints.NotNull;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

public record PosologiaRequest(
        @NotNull TipoPosologia tipo,
        Integer intervaloEmHoras,
        LocalTime primeiraDose,
        List<LocalTime> horarios,
        Set<DayOfWeek> dias,
        LocalTime horario) {
}

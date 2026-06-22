package br.com.medlembrete.dominio.posologia;

import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public final class PosologiaIntervaloFixo implements Posologia {

    private static final int HORAS_DO_DIA = 24;

    private final int intervaloEmHoras;
    private final LocalTime primeiraDose;

    public PosologiaIntervaloFixo(int intervaloEmHoras, LocalTime primeiraDose) {
        exigirIntervaloValido(intervaloEmHoras);
        this.intervaloEmHoras = intervaloEmHoras;
        this.primeiraDose = Objects.requireNonNull(primeiraDose, "Horário da primeira dose é obrigatório");
    }

    @Override
    public List<LocalTime> horariosDiarios() {
        return IntStream.iterate(0, hora -> hora < HORAS_DO_DIA, hora -> hora + intervaloEmHoras)
                .mapToObj(primeiraDose::plusHours)
                .toList();
    }

    @Override
    public RegraDeRecorrencia regraDeRecorrencia() {
        return Rrule.de("FREQ=HOURLY;INTERVAL=" + intervaloEmHoras);
    }

    @Override
    public String descricao() {
        return "A cada " + intervaloEmHoras + "h, a partir das " + primeiraDose;
    }

    private static void exigirIntervaloValido(int intervaloEmHoras) {
        if (intervaloEmHoras <= 0 || HORAS_DO_DIA % intervaloEmHoras != 0) {
            throw new IllegalArgumentException("Intervalo precisa dividir 24h de forma exata");
        }
    }
}

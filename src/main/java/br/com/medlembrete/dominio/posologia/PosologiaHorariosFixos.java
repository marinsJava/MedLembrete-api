package br.com.medlembrete.dominio.posologia;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

public final class PosologiaHorariosFixos implements Posologia {

    private final List<LocalTime> horarios;

    public PosologiaHorariosFixos(List<LocalTime> horarios) {
        exigirNaoVazio(horarios);
        this.horarios = List.copyOf(horarios);
    }

    @Override
    public List<LocalTime> horariosDiarios() {
        return horarios;
    }

    @Override
    public RegraDeRecorrencia regraDeRecorrencia() {
        return Rrule.de("FREQ=DAILY;BYHOUR=" + horasSeparadasPorVirgula() + ";BYMINUTE=0");
    }

    @Override
    public String descricao() {
        return "Todos os dias nos horários " + horarios;
    }

    private String horasSeparadasPorVirgula() {
        return horarios.stream()
                .map(LocalTime::getHour)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }

    private static void exigirNaoVazio(List<LocalTime> horarios) {
        if (horarios == null || horarios.isEmpty()) {
            throw new IllegalArgumentException("Informe ao menos um horário fixo");
        }
    }
}

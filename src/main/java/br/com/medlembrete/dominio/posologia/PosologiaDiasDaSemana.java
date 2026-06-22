package br.com.medlembrete.dominio.posologia;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public final class PosologiaDiasDaSemana implements Posologia {

    private final Set<DayOfWeek> dias;
    private final LocalTime horario;

    public PosologiaDiasDaSemana(Set<DayOfWeek> dias, LocalTime horario) {
        exigirNaoVazio(dias);
        this.dias = Set.copyOf(dias);
        this.horario = Objects.requireNonNull(horario, "Horário é obrigatório");
    }

    @Override
    public List<LocalTime> horariosDiarios() {
        return List.of(horario);
    }

    @Override
    public RegraDeRecorrencia regraDeRecorrencia() {
        return Rrule.de("FREQ=WEEKLY;BYDAY=" + diasAbreviados() + ";BYHOUR=" + horario.getHour() + ";BYMINUTE=0");
    }

    @Override
    public String descricao() {
        return "Semanalmente em " + dias + " às " + horario;
    }

    private String diasAbreviados() {
        return dias.stream()
                .map(MapaDeDias::abreviacao)
                .collect(Collectors.joining(","));
    }

    private static void exigirNaoVazio(Set<DayOfWeek> dias) {
        if (dias == null || dias.isEmpty()) {
            throw new IllegalArgumentException("Informe ao menos um dia da semana");
        }
    }
}

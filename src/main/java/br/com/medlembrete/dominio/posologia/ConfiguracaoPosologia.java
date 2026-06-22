package br.com.medlembrete.dominio.posologia;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Embeddable
public class ConfiguracaoPosologia {

    private static final String SEPARADOR = ",";

    @Enumerated(EnumType.STRING)
    private TipoPosologia tipo;

    private Integer intervaloEmHoras;
    private LocalTime horarioInicial;
    private String horariosCsv;
    private String diasCsv;

    protected ConfiguracaoPosologia() {
    }

    private ConfiguracaoPosologia(TipoPosologia tipo) {
        this.tipo = tipo;
    }

    public static ConfiguracaoPosologia intervaloFixo(int intervaloEmHoras, LocalTime primeiraDose) {
        ConfiguracaoPosologia configuracao = new ConfiguracaoPosologia(TipoPosologia.INTERVALO_FIXO);
        configuracao.intervaloEmHoras = intervaloEmHoras;
        configuracao.horarioInicial = primeiraDose;
        return configuracao;
    }

    public static ConfiguracaoPosologia horariosFixos(List<LocalTime> horarios) {
        ConfiguracaoPosologia configuracao = new ConfiguracaoPosologia(TipoPosologia.HORARIOS_FIXOS);
        configuracao.horariosCsv = juntar(horarios.stream().map(LocalTime::toString));
        return configuracao;
    }

    public static ConfiguracaoPosologia diasDaSemana(Set<DayOfWeek> dias, LocalTime horario) {
        ConfiguracaoPosologia configuracao = new ConfiguracaoPosologia(TipoPosologia.DIAS_DA_SEMANA);
        configuracao.diasCsv = juntar(dias.stream().map(DayOfWeek::name));
        configuracao.horarioInicial = horario;
        return configuracao;
    }

    public TipoPosologia tipo() {
        return tipo;
    }

    public int intervaloEmHoras() {
        return intervaloEmHoras;
    }

    public LocalTime horarioInicial() {
        return horarioInicial;
    }

    public List<LocalTime> horarios() {
        return separar(horariosCsv).stream().map(LocalTime::parse).toList();
    }

    public Set<DayOfWeek> dias() {
        return separar(diasCsv).stream().map(DayOfWeek::valueOf)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private static String juntar(java.util.stream.Stream<String> valores) {
        return valores.collect(Collectors.joining(SEPARADOR));
    }

    private static List<String> separar(String csv) {
        return List.of(csv.split(SEPARADOR));
    }
}

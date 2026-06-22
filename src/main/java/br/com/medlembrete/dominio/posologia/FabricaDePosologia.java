package br.com.medlembrete.dominio.posologia;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public final class FabricaDePosologia {

    private static final Map<TipoPosologia, Function<ConfiguracaoPosologia, Posologia>> ESTRATEGIAS = mapear();

    private FabricaDePosologia() {
    }

    public static Posologia criar(ConfiguracaoPosologia configuracao) {
        return ESTRATEGIAS.get(configuracao.tipo()).apply(configuracao);
    }

    private static Map<TipoPosologia, Function<ConfiguracaoPosologia, Posologia>> mapear() {
        Map<TipoPosologia, Function<ConfiguracaoPosologia, Posologia>> mapa = new EnumMap<>(TipoPosologia.class);
        mapa.put(TipoPosologia.INTERVALO_FIXO, FabricaDePosologia::intervaloFixo);
        mapa.put(TipoPosologia.HORARIOS_FIXOS, FabricaDePosologia::horariosFixos);
        mapa.put(TipoPosologia.DIAS_DA_SEMANA, FabricaDePosologia::diasDaSemana);
        return mapa;
    }

    private static Posologia intervaloFixo(ConfiguracaoPosologia configuracao) {
        return new PosologiaIntervaloFixo(configuracao.intervaloEmHoras(), configuracao.horarioInicial());
    }

    private static Posologia horariosFixos(ConfiguracaoPosologia configuracao) {
        return new PosologiaHorariosFixos(configuracao.horarios());
    }

    private static Posologia diasDaSemana(ConfiguracaoPosologia configuracao) {
        return new PosologiaDiasDaSemana(configuracao.dias(), configuracao.horarioInicial());
    }
}

package br.com.medlembrete.api;

import br.com.medlembrete.api.dto.PosologiaRequest;
import br.com.medlembrete.dominio.posologia.ConfiguracaoPosologia;
import br.com.medlembrete.dominio.posologia.TipoPosologia;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

final class ConversorDePosologia {

    private static final Map<TipoPosologia, Function<PosologiaRequest, ConfiguracaoPosologia>> CONVERSORES = mapear();

    private ConversorDePosologia() {
    }

    static ConfiguracaoPosologia paraConfiguracao(PosologiaRequest requisicao) {
        return CONVERSORES.get(requisicao.tipo()).apply(requisicao);
    }

    private static Map<TipoPosologia, Function<PosologiaRequest, ConfiguracaoPosologia>> mapear() {
        Map<TipoPosologia, Function<PosologiaRequest, ConfiguracaoPosologia>> mapa = new EnumMap<>(TipoPosologia.class);
        mapa.put(TipoPosologia.INTERVALO_FIXO, ConversorDePosologia::intervaloFixo);
        mapa.put(TipoPosologia.HORARIOS_FIXOS, ConversorDePosologia::horariosFixos);
        mapa.put(TipoPosologia.DIAS_DA_SEMANA, ConversorDePosologia::diasDaSemana);
        return mapa;
    }

    private static ConfiguracaoPosologia intervaloFixo(PosologiaRequest requisicao) {
        return ConfiguracaoPosologia.intervaloFixo(requisicao.intervaloEmHoras(), requisicao.primeiraDose());
    }

    private static ConfiguracaoPosologia horariosFixos(PosologiaRequest requisicao) {
        return ConfiguracaoPosologia.horariosFixos(requisicao.horarios());
    }

    private static ConfiguracaoPosologia diasDaSemana(PosologiaRequest requisicao) {
        return ConfiguracaoPosologia.diasDaSemana(requisicao.dias(), requisicao.horario());
    }
}

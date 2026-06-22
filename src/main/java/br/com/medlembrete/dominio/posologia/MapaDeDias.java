package br.com.medlembrete.dominio.posologia;

import java.time.DayOfWeek;
import java.util.EnumMap;
import java.util.Map;

final class MapaDeDias {

    private static final Map<DayOfWeek, String> ABREVIACOES = criarMapa();

    private MapaDeDias() {
    }

    static String abreviacao(DayOfWeek dia) {
        return ABREVIACOES.get(dia);
    }

    private static Map<DayOfWeek, String> criarMapa() {
        Map<DayOfWeek, String> mapa = new EnumMap<>(DayOfWeek.class);
        mapa.put(DayOfWeek.MONDAY, "MO");
        mapa.put(DayOfWeek.TUESDAY, "TU");
        mapa.put(DayOfWeek.WEDNESDAY, "WE");
        mapa.put(DayOfWeek.THURSDAY, "TH");
        mapa.put(DayOfWeek.FRIDAY, "FR");
        mapa.put(DayOfWeek.SATURDAY, "SA");
        mapa.put(DayOfWeek.SUNDAY, "SU");
        return mapa;
    }
}

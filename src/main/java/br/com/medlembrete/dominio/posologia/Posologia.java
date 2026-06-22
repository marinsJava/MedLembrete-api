package br.com.medlembrete.dominio.posologia;

import java.time.LocalTime;
import java.util.List;

public interface Posologia {

    List<LocalTime> horariosDiarios();

    RegraDeRecorrencia regraDeRecorrencia();

    String descricao();

    default int dosesPorDia() {
        return horariosDiarios().size();
    }

    default int diasPara(int totalDeDoses) {
        return (int) Math.ceil((double) totalDeDoses / dosesPorDia());
    }
}

package br.com.medlembrete.dominio.posologia;

import java.util.Objects;

public record RegraDeRecorrencia(String rrule) {

    public RegraDeRecorrencia {
        Objects.requireNonNull(rrule, "Regra de recorrência é obrigatória");
    }

    @Override
    public String toString() {
        return rrule;
    }
}

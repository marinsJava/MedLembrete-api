package br.com.medlembrete.dominio.posologia;

final class Rrule {

    private static final String PREFIXO = "RRULE:";

    private Rrule() {
    }

    static RegraDeRecorrencia de(String corpo) {
        return new RegraDeRecorrencia(PREFIXO + corpo);
    }
}

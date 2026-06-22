package br.com.medlembrete.dominio.tratamento;

import java.util.Collection;
import java.util.List;

public final class DetectorDeConflitos {

    public List<Conflito> detectar(Tratamento candidato, Collection<Tratamento> ativos) {
        return ativos.stream()
                .filter(candidato::conflitaCom)
                .map(existente -> new Conflito(candidato, existente))
                .toList();
    }
}

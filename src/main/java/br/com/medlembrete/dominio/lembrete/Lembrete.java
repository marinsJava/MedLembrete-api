package br.com.medlembrete.dominio.lembrete;

import br.com.medlembrete.dominio.posologia.RegraDeRecorrencia;
import br.com.medlembrete.dominio.tratamento.Periodo;

public record Lembrete(String titulo, String descricao, Periodo periodo, RegraDeRecorrencia recorrencia) {
}

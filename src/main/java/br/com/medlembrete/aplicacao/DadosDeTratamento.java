package br.com.medlembrete.aplicacao;

import br.com.medlembrete.dominio.posologia.ConfiguracaoPosologia;
import br.com.medlembrete.dominio.tratamento.Periodo;

public record DadosDeTratamento(ConfiguracaoPosologia posologia, Periodo periodo) {
}

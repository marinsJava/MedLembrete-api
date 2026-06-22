package br.com.medlembrete.dominio.tratamento;

public record Conflito(Tratamento candidato, Tratamento existente) {

    public String descricao() {
        return "Conflito de princípio ativo entre " + candidato.medicamento().nomeComercial()
                + " e " + existente.medicamento().nomeComercial();
    }
}

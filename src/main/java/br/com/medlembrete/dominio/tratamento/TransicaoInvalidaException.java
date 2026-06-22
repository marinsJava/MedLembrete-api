package br.com.medlembrete.dominio.tratamento;

public class TransicaoInvalidaException extends RuntimeException {

    public TransicaoInvalidaException(String operacao, String estado) {
        super("Não é possível " + operacao + " um tratamento no estado " + estado);
    }
}

package br.com.medlembrete.dominio.tratamento;

public class TratamentoInvalidoException extends RuntimeException {

    public TratamentoInvalidoException(String motivo) {
        super(motivo);
    }
}

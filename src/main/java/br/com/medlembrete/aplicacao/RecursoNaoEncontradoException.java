package br.com.medlembrete.aplicacao;

public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String recurso, Long id) {
        super(recurso + " de id " + id + " não encontrado");
    }
}

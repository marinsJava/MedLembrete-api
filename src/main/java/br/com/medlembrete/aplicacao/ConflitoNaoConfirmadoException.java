package br.com.medlembrete.aplicacao;

import br.com.medlembrete.dominio.tratamento.Conflito;
import java.util.List;

public class ConflitoNaoConfirmadoException extends RuntimeException {

    private final transient List<Conflito> conflitos;

    public ConflitoNaoConfirmadoException(List<Conflito> conflitos) {
        super("Ativação bloqueada por conflito de princípio ativo (RN04)");
        this.conflitos = List.copyOf(conflitos);
    }

    public List<Conflito> conflitos() {
        return conflitos;
    }
}

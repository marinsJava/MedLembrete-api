package br.com.medlembrete.api;

import br.com.medlembrete.api.dto.ErroResponse;
import br.com.medlembrete.aplicacao.ConflitoNaoConfirmadoException;
import br.com.medlembrete.aplicacao.RecursoNaoEncontradoException;
import br.com.medlembrete.dominio.tratamento.Conflito;
import br.com.medlembrete.dominio.tratamento.TransicaoInvalidaException;
import br.com.medlembrete.dominio.tratamento.TratamentoInvalidoException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManipuladorDeErros {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> aoNaoEncontrar(RecursoNaoEncontradoException excecao) {
        return resposta(HttpStatus.NOT_FOUND, excecao.getMessage());
    }

    @ExceptionHandler(TransicaoInvalidaException.class)
    public ResponseEntity<ErroResponse> aoTransicaoInvalida(TransicaoInvalidaException excecao) {
        return resposta(HttpStatus.CONFLICT, excecao.getMessage());
    }

    @ExceptionHandler(TratamentoInvalidoException.class)
    public ResponseEntity<ErroResponse> aoTratamentoInvalido(TratamentoInvalidoException excecao) {
        return resposta(HttpStatus.UNPROCESSABLE_ENTITY, excecao.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroResponse> aoArgumentoInvalido(IllegalArgumentException excecao) {
        return resposta(HttpStatus.BAD_REQUEST, excecao.getMessage());
    }

    @ExceptionHandler(ConflitoNaoConfirmadoException.class)
    public ResponseEntity<ErroResponse> aoConflito(ConflitoNaoConfirmadoException excecao) {
        ErroResponse corpo = ErroResponse.de(HttpStatus.CONFLICT.value(), excecao.getMessage(), descrever(excecao.conflitos()));
        return ResponseEntity.status(HttpStatus.CONFLICT).body(corpo);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> aoValidar(MethodArgumentNotValidException excecao) {
        ErroResponse corpo = ErroResponse.de(HttpStatus.BAD_REQUEST.value(), "Dados inválidos", camposInvalidos(excecao));
        return ResponseEntity.badRequest().body(corpo);
    }

    private static ResponseEntity<ErroResponse> resposta(HttpStatus status, String mensagem) {
        return ResponseEntity.status(status).body(ErroResponse.de(status.value(), mensagem));
    }

    private static List<String> descrever(List<Conflito> conflitos) {
        return conflitos.stream().map(Conflito::descricao).toList();
    }

    private static List<String> camposInvalidos(MethodArgumentNotValidException excecao) {
        return excecao.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .toList();
    }
}

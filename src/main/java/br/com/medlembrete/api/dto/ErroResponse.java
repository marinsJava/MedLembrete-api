package br.com.medlembrete.api.dto;

import java.util.List;

public record ErroResponse(int status, String mensagem, List<String> detalhes) {

    public static ErroResponse de(int status, String mensagem) {
        return new ErroResponse(status, mensagem, List.of());
    }

    public static ErroResponse de(int status, String mensagem, List<String> detalhes) {
        return new ErroResponse(status, mensagem, detalhes);
    }
}

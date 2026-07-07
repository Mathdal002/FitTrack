package br.com.fittrack.auth.exception;

public record ErroValidacaoResponse(
        String campo,
        String mensagem) {
}

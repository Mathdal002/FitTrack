package br.com.fittrack.auth.exception;

import java.time.OffsetDateTime;
import java.util.List;

public record ErroResponse(
        OffsetDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String path,
        List<ErroValidacaoResponse> campos) {
}

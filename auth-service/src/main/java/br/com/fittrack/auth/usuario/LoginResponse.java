package br.com.fittrack.auth.usuario;

import java.time.OffsetDateTime;

public record LoginResponse(
        String tipo,
        String token,
        OffsetDateTime expiraEm,
        UsuarioResponse usuario) {
}

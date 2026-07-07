package br.com.fittrack.auth.security;

import java.time.OffsetDateTime;

public record TokenGerado(
        String token,
        OffsetDateTime expiraEm) {
}

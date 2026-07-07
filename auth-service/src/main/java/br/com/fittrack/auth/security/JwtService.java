package br.com.fittrack.auth.security;

import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import br.com.fittrack.auth.usuario.Usuario;

@Service
public class JwtService {

    private final String secret;
    private final long expirationSeconds;

    public JwtService(
            @Value("${fittrack.jwt.secret}") String secret,
            @Value("${fittrack.jwt.expiration-seconds}") long expirationSeconds) {
        this.secret = secret;
        this.expirationSeconds = expirationSeconds;
    }

    public TokenGerado gerarToken(Usuario usuario) {
        OffsetDateTime emitidoEm = OffsetDateTime.now(ZoneOffset.UTC);
        OffsetDateTime expiraEm = emitidoEm.plusSeconds(expirationSeconds);

        String headerJson = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
        String payloadJson = """
                {"sub":"%s","nome":"%s","email":"%s","perfil":"%s","status":"%s","iat":%d,"exp":%d}
                """.formatted(
                escapeJson(usuario.getId().toString()),
                escapeJson(usuario.getNome()),
                escapeJson(usuario.getEmail()),
                usuario.getPerfil().name(),
                usuario.getStatus().name(),
                emitidoEm.toEpochSecond(),
                expiraEm.toEpochSecond())
                .trim();

        String headerBase64 = toBase64Url(headerJson);
        String payloadBase64 = toBase64Url(payloadJson);
        String assinatura = assinar(headerBase64 + "." + payloadBase64);

        return new TokenGerado(headerBase64 + "." + payloadBase64 + "." + assinatura, expiraEm);
    }

    private String toBase64Url(String valor) {
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }

    private String escapeJson(String valor) {
        return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }

    private String assinar(String conteudo) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);

            byte[] assinatura = mac.doFinal(conteudo.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(assinatura);
        } catch (Exception exception) {
            throw new IllegalStateException("Erro ao assinar token JWT.", exception);
        }
    }
}

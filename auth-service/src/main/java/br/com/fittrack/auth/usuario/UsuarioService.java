package br.com.fittrack.auth.usuario;

import java.time.OffsetDateTime;
import java.util.Locale;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario cadastrarInstrutor(CadastroInstrutorRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Já existe um usuário cadastrado com este e-mail.");
        }

        OffsetDateTime agora = OffsetDateTime.now();

        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                request.nome().trim(),
                request.email().trim().toLowerCase(Locale.ROOT),
                passwordEncoder.encode(request.senha()),
                Perfil.INSTRUTOR,
                StatusUsuario.PENDENTE,
                request.crefNumero().trim(),
                request.crefUf().trim().toUpperCase(Locale.ROOT),
                request.curriculoUrl().trim(),
                null,
                agora,
                agora);

        return usuarioRepository.save(usuario);
    }
}

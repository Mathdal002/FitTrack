package br.com.fittrack.auth.usuario;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    private UUID id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 180)
    private String email;

    @Column(name = "senha_hash", nullable = false)
    private String senhaHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Perfil perfil;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusUsuario status;

    @Column(name = "cref_numero", length = 30)
    private String crefNumero;

    @Column(name = "cref_uf", length = 2)
    private String crefUf;

    @Column(name = "curriculo_url", length = 500)
    private String curriculoUrl;

    @Column(name = "justificativa_rejeicao", length = 500)
    private String justificativaRejeicao;

    @Column(name = "criado_em", nullable = false)
    private OffsetDateTime criadoEm;

    @Column(name = "atualizado_em", nullable = false)
    private OffsetDateTime atualizadoEm;

    protected Usuario() {
    }

    public Usuario(UUID id, String nome, String email, String senhaHash, Perfil perfil, StatusUsuario status,
            String crefNumero, String crefUf, String curriculoUrl, String justificativaRejeicao,
            OffsetDateTime criadoEm, OffsetDateTime atualizadoEm) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
        this.perfil = perfil;
        this.status = status;
        this.crefNumero = crefNumero;
        this.crefUf = crefUf;
        this.curriculoUrl = curriculoUrl;
        this.justificativaRejeicao = justificativaRejeicao;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public StatusUsuario getStatus() {
        return status;
    }

    public String getCrefNumero() {
        return crefNumero;
    }

    public String getCrefUf() {
        return crefUf;
    }

    public String getCurriculoUrl() {
        return curriculoUrl;
    }

    public String getJustificativaRejeicao() {
        return justificativaRejeicao;
    }

    public OffsetDateTime getCriadoEm() {
        return criadoEm;
    }

    public OffsetDateTime getAtualizadoEm() {
        return atualizadoEm;
    }
}

CREATE TABLE usuarios (
    id UUID PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,

    perfil VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL,

    cref_numero VARCHAR(30),
    cref_uf CHAR(2),
    curriculo_url VARCHAR(500),
    justificativa_rejeicao VARCHAR(500),

    criado_em TIMESTAMP WITH TIME ZONE NOT NULL,
    atualizado_em TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT usuarios_perfil_check
        CHECK (perfil IN ('ADMIN', 'INSTRUTOR', 'ALUNO')),

    CONSTRAINT usuarios_status_check
        CHECK (status IN ('PENDENTE', 'ATIVO', 'REJEITADO', 'SUSPENSO')),

    CONSTRAINT usuarios_instrutor_dados_check
        CHECK (
            perfil <> 'INSTRUTOR'
            OR (
                cref_numero IS NOT NULL
                AND cref_uf IS NOT NULL
                AND curriculo_url IS NOT NULL
            )
        )
);
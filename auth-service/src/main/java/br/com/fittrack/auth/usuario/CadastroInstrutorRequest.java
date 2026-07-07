package br.com.fittrack.auth.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CadastroInstrutorRequest(

        @NotBlank
        @Size(max = 120)
        String nome,

        @NotBlank
        @Email
        @Size(max = 180)
        String email,

        @NotBlank
        @Size(min = 8, max = 72)
        String senha,

        @NotBlank
        @Size(max = 30)
        String crefNumero,

        @NotBlank
        @Pattern(regexp = "^[A-Za-z]{2}$", message = "deve conter a UF com 2 letras")
        String crefUf,

        @NotBlank
        @Size(max = 500)
        String curriculoUrl) {
}

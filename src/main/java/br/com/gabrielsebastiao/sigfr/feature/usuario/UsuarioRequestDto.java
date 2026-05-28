package br.com.gabrielsebastiao.sigfr.feature.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequestDto(
        @NotBlank(message = "O nome não pode ser vazio")
        String nome,
        
        @NotBlank(message = "O email não pode ser vazio")
        @Email(message = "Email inválido")
        String email,
        
        @NotBlank(message = "A senha não pode ser vazia")
        String senha,
        
        @NotNull(message = "A role (perfil) não pode ser nula")
        UsuarioRole role
) {
}

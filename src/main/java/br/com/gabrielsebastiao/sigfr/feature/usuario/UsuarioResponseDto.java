package br.com.gabrielsebastiao.sigfr.feature.usuario;

import java.util.UUID;

public record UsuarioResponseDto(
        UUID id,
        String nome,
        String email,
        UsuarioRole role
) {
    public UsuarioResponseDto(UsuarioEntity entity) {
        this(entity.getId(), entity.getNome(), entity.getEmail(), entity.getRole());
    }
}

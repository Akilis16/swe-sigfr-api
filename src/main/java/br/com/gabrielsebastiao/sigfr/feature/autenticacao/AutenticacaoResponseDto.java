package br.com.gabrielsebastiao.sigfr.feature.autenticacao;

import br.com.gabrielsebastiao.sigfr.feature.usuario.UsuarioRole;

public record AutenticacaoResponseDto(
        String token,
        UsuarioRole role
) {
}

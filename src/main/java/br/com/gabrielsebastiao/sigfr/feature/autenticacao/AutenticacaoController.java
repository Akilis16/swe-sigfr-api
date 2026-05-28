package br.com.gabrielsebastiao.sigfr.feature.autenticacao;

import br.com.gabrielsebastiao.sigfr.feature.usuario.UsuarioEntity;
import br.com.gabrielsebastiao.sigfr.infrastructure.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AutenticacaoController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<AutenticacaoResponseDto> login(@RequestBody @Valid AutenticacaoRequestDto dto) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        UsuarioEntity usuarioLogado = (UsuarioEntity) auth.getPrincipal();
        var token = tokenService.gerarToken(usuarioLogado);

        return ResponseEntity.ok(new AutenticacaoResponseDto(token, usuarioLogado.getRole()));
    }
}

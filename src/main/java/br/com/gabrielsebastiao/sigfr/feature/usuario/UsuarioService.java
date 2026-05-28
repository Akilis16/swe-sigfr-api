package br.com.gabrielsebastiao.sigfr.feature.usuario;

import br.com.gabrielsebastiao.sigfr.infrastructure.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioResponseDto cadastrar(UsuarioRequestDto dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new RegraNegocioException("E-mail já cadastrado no sistema.");
        }

        String senhaCriptografada = passwordEncoder.encode(dto.senha());

        UsuarioEntity novoUsuario = new UsuarioEntity(
                dto.nome().trim().toUpperCase(),
                dto.email(),
                senhaCriptografada,
                dto.role()
        );

        repository.save(novoUsuario);

        return new UsuarioResponseDto(novoUsuario);
    }

    public List<UsuarioResponseDto> listarTodos() {
        return repository.findAll().stream().map(UsuarioResponseDto::new).collect(Collectors.toList());
    }
}

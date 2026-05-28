package br.com.gabrielsebastiao.sigfr.infrastructure.config;

import br.com.gabrielsebastiao.sigfr.feature.usuario.UsuarioEntity;
import br.com.gabrielsebastiao.sigfr.feature.usuario.UsuarioRepository;
import br.com.gabrielsebastiao.sigfr.feature.usuario.UsuarioRole;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${sigfr.admin.email}")
    private String adminEmail;

    @Value("${sigfr.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) throws Exception {
        if (!usuarioRepository.existsByEmail(adminEmail)) {
            UsuarioEntity admin = new UsuarioEntity(
                    "Administrador Padrão",
                    adminEmail,
                    passwordEncoder.encode(adminPassword),
                    UsuarioRole.ADMINISTRADOR);
            usuarioRepository.save(admin);
            System.out
                    .println("Usuário administrador padrão criado com sucesso: " + adminEmail + " / " + adminPassword);
        }
    }
}

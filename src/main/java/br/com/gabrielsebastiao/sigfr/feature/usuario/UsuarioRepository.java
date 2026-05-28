package br.com.gabrielsebastiao.sigfr.feature.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, UUID> {
    UserDetails findByEmail(String email);
    boolean existsByEmail(String email);
}

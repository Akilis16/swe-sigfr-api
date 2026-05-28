package br.com.gabrielsebastiao.sigfr.feature.usuario;

public enum UsuarioRole {
    ADMINISTRADOR("ADMINISTRADOR"),
    FUNCIONARIO("FUNCIONARIO");

    private final String role;

    UsuarioRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}

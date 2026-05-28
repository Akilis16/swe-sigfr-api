package br.com.gabrielsebastiao.sigfr.infrastructure.exception;

public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String message) {
        super(message);
    }
}

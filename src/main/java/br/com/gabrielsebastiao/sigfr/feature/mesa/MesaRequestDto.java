package br.com.gabrielsebastiao.sigfr.feature.mesa;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MesaRequestDto(
        @NotBlank(message = "A identificação da mesa não pode ser vazia")
        String identificacao,
        
        @NotNull(message = "A capacidade não pode ser nula")
        @Min(value = 1, message = "A capacidade mínima é 1")
        Integer capacidade
) {
}

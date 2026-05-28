package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FilaEsperaRequestDto(
        @NotBlank(message = "O nome do cliente não pode ser vazio")
        String nomeCliente,

        @NotNull(message = "A quantidade de pessoas não pode ser nula")
        @Min(value = 1, message = "A quantidade de pessoas deve ser no mínimo 1")
        Integer quantidadePessoas
) {
}

package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import jakarta.validation.constraints.NotNull;

public record AlocarMesaRequestDto(
        @NotNull(message = "O ID da mesa é obrigatório")
        Long mesaId,

        @NotNull(message = "O ID do cliente na fila é obrigatório")
        Long filaEsperaId
) {
}

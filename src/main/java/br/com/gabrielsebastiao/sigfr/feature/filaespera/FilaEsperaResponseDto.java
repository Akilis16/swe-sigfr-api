package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import java.time.LocalDateTime;

public record FilaEsperaResponseDto(
        Long id,
        String nomeCliente,
        Integer quantidadePessoas,
        LocalDateTime horarioEntrada
) {
    public FilaEsperaResponseDto(FilaEsperaEntity entity) {
        this(entity.getId(), entity.getNomeCliente(), entity.getQuantidadePessoas(), entity.getHorarioEntrada());
    }
}

package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import java.time.LocalDateTime;

public record AtendimentoResponseDto(
        Long id,
        Long mesaId,
        String nomeCliente,
        LocalDateTime horarioInicio,
        LocalDateTime horarioFim
) {
    public AtendimentoResponseDto(AtendimentoEntity entity) {
        this(
                entity.getId(),
                entity.getMesa().getId(),
                entity.getNomeCliente(),
                entity.getHorarioInicio(),
                entity.getHorarioFim()
        );
    }
}

package br.com.gabrielsebastiao.sigfr.feature.mesa;

public record MesaResponseDto(
        Long id,
        String identificacao,
        Integer capacidade,
        MesaStatus status
) {
    public MesaResponseDto(MesaEntity entity) {
        this(entity.getId(), entity.getIdentificacao(), entity.getCapacidade(), entity.getStatus());
    }
}

package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import br.com.gabrielsebastiao.sigfr.feature.filaespera.FilaEsperaEntity;
import br.com.gabrielsebastiao.sigfr.feature.filaespera.FilaEsperaRepository;
import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaEntity;
import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaRepository;
import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaStatus;
import br.com.gabrielsebastiao.sigfr.infrastructure.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final MesaRepository mesaRepository;
    private final FilaEsperaRepository filaEsperaRepository;

    @Transactional
    public AtendimentoResponseDto alocarClienteNaMesa(AlocarMesaRequestDto dto) {
        MesaEntity mesa = mesaRepository.findById(dto.mesaId())
                .orElseThrow(() -> new RegraNegocioException("Mesa não encontrada."));

        if (mesa.getStatus() != MesaStatus.LIVRE) {
            throw new RegraNegocioException("A mesa alvo não está LIVRE.");
        }

        FilaEsperaEntity fila = filaEsperaRepository.findById(dto.filaEsperaId())
                .orElseThrow(() -> new RegraNegocioException("Cliente não encontrado na fila de espera."));

        if (mesa.getCapacidade() < fila.getQuantidadePessoas()) {
            throw new RegraNegocioException("A capacidade da mesa é menor que a quantidade de pessoas do cliente.");
        }

        mesa.setStatus(MesaStatus.OCUPADA);
        mesaRepository.save(mesa);

        AtendimentoEntity atendimento = new AtendimentoEntity(mesa, fila.getNomeCliente());
        atendimentoRepository.save(atendimento);

        filaEsperaRepository.delete(fila);

        return new AtendimentoResponseDto(atendimento);
    }

    @Transactional
    public AtendimentoResponseDto liberarMesa(Long mesaId) {
        MesaEntity mesa = mesaRepository.findById(mesaId)
                .orElseThrow(() -> new RegraNegocioException("Mesa não encontrada."));

        AtendimentoEntity atendimento = atendimentoRepository.findByMesaIdAndHorarioFimIsNull(mesaId)
                .orElseThrow(() -> new RegraNegocioException("Não há atendimento ativo para esta mesa."));

        atendimento.setHorarioFim(LocalDateTime.now());
        atendimentoRepository.save(atendimento);

        mesa.setStatus(MesaStatus.LIVRE);
        mesaRepository.save(mesa);

        return new AtendimentoResponseDto(atendimento);
    }

    public Double obterTempoMedioEsperaMinutos() {
        Double avgSeconds = atendimentoRepository.getTempoMedioEsperaSegundos();
        if (avgSeconds == null) {
            return 0.0;
        }
        return avgSeconds / 60.0;
    }

    public java.util.List<AtendimentoResponseDto> listarTodos() {
        return atendimentoRepository.findAll().stream()
                .map(AtendimentoResponseDto::new)
                .toList();
    }
}

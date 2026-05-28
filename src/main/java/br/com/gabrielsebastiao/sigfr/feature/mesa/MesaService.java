package br.com.gabrielsebastiao.sigfr.feature.mesa;

import br.com.gabrielsebastiao.sigfr.infrastructure.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository repository;

    public MesaResponseDto cadastrar(MesaRequestDto dto) {
        MesaEntity mesa = new MesaEntity(dto.identificacao(), dto.capacidade());
        repository.save(mesa);
        return new MesaResponseDto(mesa);
    }

    public List<MesaResponseDto> listarTodas() {
        return repository.findAll().stream().map(MesaResponseDto::new).collect(Collectors.toList());
    }

    public MesaResponseDto atualizarStatus(Long id, MesaStatus novoStatus) {
        MesaEntity mesa = repository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Mesa não encontrada."));
                
        if (mesa.getStatus() == MesaStatus.OCUPADA) {
            throw new RegraNegocioException("A mesa está atualmente OCUPADA. Finalize o atendimento ativo em /atendimentos/mesa/{id}/liberar para alterar seu status.");
        }

        if (novoStatus == MesaStatus.OCUPADA) {
            throw new RegraNegocioException("Não é possível definir o status como OCUPADA manualmente. Para ocupar uma mesa, você deve iniciar um atendimento alocando um cliente da fila.");
        }

        mesa.setStatus(novoStatus);
        repository.save(mesa);
        return new MesaResponseDto(mesa);
    }
}

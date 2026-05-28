package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import br.com.gabrielsebastiao.sigfr.infrastructure.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FilaEsperaService {

    private final FilaEsperaRepository repository;

    public FilaEsperaResponseDto adicionarCliente(FilaEsperaRequestDto dto) {
        String nomeNormalizado = dto.nomeCliente().trim().toUpperCase();
        if (repository.existsByNomeClienteIgnoreCase(nomeNormalizado)) {
            throw new RegraNegocioException("O cliente já está ativamente aguardando na fila.");
        }

        FilaEsperaEntity fila = new FilaEsperaEntity(nomeNormalizado, dto.quantidadePessoas());
        repository.save(fila);
        return new FilaEsperaResponseDto(fila);
    }

    public List<FilaEsperaResponseDto> listarFila() {
        return repository.findAllByOrderByHorarioEntradaAsc().stream()
                .map(FilaEsperaResponseDto::new)
                .collect(Collectors.toList());
    }

    public void removerCliente(Long id) {
        if (!repository.existsById(id)) {
            throw new RegraNegocioException("Cliente não encontrado na fila.");
        }
        repository.deleteById(id);
    }
}

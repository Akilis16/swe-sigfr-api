package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/atendimentos")
@RequiredArgsConstructor
public class AtendimentoController {

    private final AtendimentoService service;

    @PostMapping("/alocar")
    public ResponseEntity<AtendimentoResponseDto> alocarClienteNaMesa(@RequestBody @Valid AlocarMesaRequestDto dto) {
        AtendimentoResponseDto response = service.alocarClienteNaMesa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/mesa/{mesaId}/liberar")
    public ResponseEntity<AtendimentoResponseDto> liberarMesa(@PathVariable Long mesaId) {
        return ResponseEntity.ok(service.liberarMesa(mesaId));
    }

    @GetMapping("/estimativa-espera")
    public ResponseEntity<Double> obterEstimativaEspera() {
        return ResponseEntity.ok(service.obterTempoMedioEsperaMinutos());
    }

    @GetMapping
    public ResponseEntity<java.util.List<AtendimentoResponseDto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }
}

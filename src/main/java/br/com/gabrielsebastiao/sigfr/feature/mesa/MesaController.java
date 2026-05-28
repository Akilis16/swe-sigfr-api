package br.com.gabrielsebastiao.sigfr.feature.mesa;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService service;

    @PostMapping
    public ResponseEntity<MesaResponseDto> cadastrar(@RequestBody @Valid MesaRequestDto dto) {
        MesaResponseDto response = service.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MesaResponseDto>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MesaResponseDto> atualizarStatus(@PathVariable Long id, @RequestParam MesaStatus status) {
        return ResponseEntity.ok(service.atualizarStatus(id, status));
    }
}

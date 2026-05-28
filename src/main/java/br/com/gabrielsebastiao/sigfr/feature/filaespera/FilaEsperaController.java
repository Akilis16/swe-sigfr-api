package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fila")
@RequiredArgsConstructor
public class FilaEsperaController {

    private final FilaEsperaService service;

    @PostMapping
    public ResponseEntity<FilaEsperaResponseDto> adicionarCliente(@RequestBody @Valid FilaEsperaRequestDto dto) {
        FilaEsperaResponseDto response = service.adicionarCliente(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<FilaEsperaResponseDto>> listarFila() {
        return ResponseEntity.ok(service.listarFila());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerCliente(@PathVariable Long id) {
        service.removerCliente(id);
        return ResponseEntity.noContent().build();
    }
}

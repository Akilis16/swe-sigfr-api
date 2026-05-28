package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilaEsperaRepository extends JpaRepository<FilaEsperaEntity, Long> {
    boolean existsByNomeClienteIgnoreCase(String nomeCliente);
    List<FilaEsperaEntity> findAllByOrderByHorarioEntradaAsc();
}

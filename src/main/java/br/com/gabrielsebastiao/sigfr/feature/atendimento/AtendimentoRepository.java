package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import jakarta.persistence.QueryHint;
import static org.hibernate.jpa.HibernateHints.HINT_FETCH_SIZE;

import java.util.Optional;
import java.util.stream.Stream;

public interface AtendimentoRepository extends JpaRepository<AtendimentoEntity, Long> {
    Optional<AtendimentoEntity> findByMesaIdAndHorarioFimIsNull(Long mesaId);

    @Query(value = "SELECT AVG(EXTRACT(EPOCH FROM (a.horario_fim - a.horario_inicio))) FROM atendimentos a WHERE a.horario_fim IS NOT NULL", nativeQuery = true)
    Double getTempoMedioEsperaSegundos();

    @QueryHints(value = {
            @QueryHint(name = HINT_FETCH_SIZE, value = "500")
    })
    Stream<AtendimentoEntity> readAllBy();
}

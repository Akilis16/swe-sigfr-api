package br.com.gabrielsebastiao.sigfr.feature.atendimento;

import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Table(name = "atendimentos")
@Entity(name = "Atendimento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class AtendimentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mesa_id")
    private MesaEntity mesa;

    private String nomeCliente;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime horarioInicio;

    private LocalDateTime horarioFim;

    public AtendimentoEntity(MesaEntity mesa, String nomeCliente) {
        this.mesa = mesa;
        this.nomeCliente = nomeCliente;
    }
}

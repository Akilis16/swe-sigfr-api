package br.com.gabrielsebastiao.sigfr.feature.filaespera;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Table(name = "fila_espera")
@Entity(name = "FilaEspera")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class FilaEsperaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCliente;

    private Integer quantidadePessoas;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime horarioEntrada;

    public FilaEsperaEntity(String nomeCliente, Integer quantidadePessoas) {
        this.nomeCliente = nomeCliente;
        this.quantidadePessoas = quantidadePessoas;
    }
}

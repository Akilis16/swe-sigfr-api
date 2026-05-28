package br.com.gabrielsebastiao.sigfr.feature.mesa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "mesas")
@Entity(name = "Mesa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class MesaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String identificacao;

    private Integer capacidade;

    @Enumerated(EnumType.STRING)
    private MesaStatus status;

    public MesaEntity(String identificacao, Integer capacidade) {
        this.identificacao = identificacao;
        this.capacidade = capacidade;
        this.status = MesaStatus.LIVRE;
    }
}

package com.spring_boot_gimnasio.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Embeddable//marca una clase como un tipo que puede ser incrustado en otra entidad como parte de su clave primaria
@Getter
@Setter
@EqualsAndHashCode
public class DetalleComprobantePagoId implements Serializable {

    @Column(name = "comprobante_id", nullable = false)
    private Long comprobanteId;

    @Column(name = "matricula_id", nullable = false)
    private Long matriculaId;
}

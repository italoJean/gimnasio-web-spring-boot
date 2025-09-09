package com.spring_boot_gimnasio.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "detalle_comprobante_pago")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetalleComprobantePago {

    @EmbeddedId //se aplica a un campo en una entidad que es una instancia de una clase @Embeddable
    private DetalleComprobantePagoId id;

    @MapsId("comprobanteId")// Mapea el campo 'comprobanteId' de la clave compuesta
    @ManyToOne
    @JoinColumn(name = "comprobante_id" )
    private ComprobantePago comprobante;

    @MapsId("matriculaId")// Mapea el campo 'matriculaId' de la clave compuesta
    @ManyToOne
    @JoinColumn(name = "matricula_id")
    private Matricula matricula;

    private String descripcion;

    @Column(nullable = false)
    private Double monto;
}

package com.spring_boot_gimnasio.persistence.entity;

import com.spring_boot_gimnasio.persistence.enums.MetodoPagoEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "comprobante_pago")
public class ComprobantePago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id",nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_emision",nullable = false)
    private LocalDateTime fechaEmision;

    @Column(name = "numero_boleta", unique = true, nullable = false)
    private String numeroBoleta;

    @Column(name = "metodo_pago",nullable = false)
    @Enumerated(EnumType.STRING)
    private MetodoPagoEnum metodoPago;

    @Column(name = "monto_total",nullable = false)
    private Double montoTotal;

    @OneToMany(mappedBy = "comprobante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleComprobantePago> detallesPago = new ArrayList<>();

}

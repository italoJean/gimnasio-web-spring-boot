package com.spring_boot_gimnasio.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "membresia_id", nullable = false)
    private Menbresia membresia;

    @ManyToOne
    @JoinColumn(name = "tipo_matricula_id", nullable = false)
    private TipoMatricula tipoMatricula;

    @ManyToOne
    @JoinColumn(name = "estado_matricula_id", nullable = false)
    private EstadoMatricula estadoMatricula;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @OneToMany(mappedBy = "matricula", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleComprobantePago> detallesPago=new ArrayList<>();
}

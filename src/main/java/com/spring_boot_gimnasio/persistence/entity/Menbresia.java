package com.spring_boot_gimnasio.persistence.entity;

import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "membresias")
public class Menbresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(name = "duracion_dias",nullable = false)
    private int duracionDias;

    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoMenbresiaEnum estado;
}

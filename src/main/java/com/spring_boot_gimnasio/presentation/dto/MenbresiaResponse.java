package com.spring_boot_gimnasio.presentation.dto;

import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenbresiaResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private int duracionDias;
    private Double precio;
    private EstadoMenbresiaEnum estado;
}

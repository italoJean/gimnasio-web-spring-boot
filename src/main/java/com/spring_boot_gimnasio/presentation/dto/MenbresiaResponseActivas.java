package com.spring_boot_gimnasio.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenbresiaResponseActivas {

    private Long id;
    private String nombre;
    private String descripcion;
    private int duracionDias;
    private Double precio;
}

package com.spring_boot_gimnasio.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatriculaResponse {

    private Long id;
    private String usuarioNombre;
    private String usuarioApellido;
    private String usuarioNumeroDocumento;
    private String membresia;
    private String tipoMatricula;
    private String estadoMatricula;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}

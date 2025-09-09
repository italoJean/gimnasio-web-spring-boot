package com.spring_boot_gimnasio.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatriculaRequest {

    private Long usuarioId;
    private Long membresiaId;
    private Long tipoMatriculaId;
  //  private LocalDate fechaInicio;
    private LocalDate fechaFin; // solo para actualizar matricula ************* corregir mas adelante
    private Long estadoMatriculaId;

}

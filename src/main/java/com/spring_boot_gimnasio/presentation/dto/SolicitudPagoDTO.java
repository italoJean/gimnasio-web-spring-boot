package com.spring_boot_gimnasio.presentation.dto;

import com.spring_boot_gimnasio.persistence.enums.MetodoPagoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudPagoDTO {

    private Long matriculaId;
    private Double monto;
    private MetodoPagoEnum metodoPago;
}

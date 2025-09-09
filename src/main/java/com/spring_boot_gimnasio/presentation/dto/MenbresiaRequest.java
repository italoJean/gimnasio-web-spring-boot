package com.spring_boot_gimnasio.presentation.dto;

import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenbresiaRequest {

    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(max = 50, message = "El nombre no puede tener mas de 50 caracteres")
    private String nombre;

    @Size(max = 200, message = "La descripcion no puede tener mas de 200 caracteres")
    private String descripcion;

    @Min(value = 1, message = "La duracion debe ser al menos de 1 dias")
    private int duracionDias;

    @NotNull(message = "El precio no puede estar vacio")
    @Positive(message = "El precio debe ser un valor positivo")
    @Digits(integer = 5, fraction = 2, message = "Maximo 5 digitos y 2 decimales")
    @DecimalMin(value = "1.0", inclusive = true, message = "El precio debe ser al menos de 1")
    private Double precio;

    //@NotNull(message = "El estado de la menbresia no puede estar vacio")
    private EstadoMenbresiaEnum estado;
}

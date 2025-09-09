package com.spring_boot_gimnasio.presentation.dto;

import com.spring_boot_gimnasio.persistence.enums.TipoDocumentoEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {

    @Email(message = "El correo electronico debe tener un formato valido")
    @NotBlank(message = "El correo es obligatorio")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min=6, max=20, message = "La contraseña debe tener entre 6 y 20 caracteres")
    private String password;

    @NotBlank(message = "El nonmbre es obligatorio")
    @Size(max=50, message = "El nombre no debe superar los 50 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio.")
    @Size(max = 50, message = "El apellido no debe superar los 50 caracteres.")
    private String apellido;

    @NotNull(message = "El numero de telefono es obligatorio")
    private String telefono;

    @NotBlank(message = "El número de documento es obligatorio.")
    private String numeroDocumento;

    //@NotBlank
    @NotNull
    private TipoDocumentoEnum tipoDocumento;

    @NotNull
    private Long tipoUsuarioId;
}

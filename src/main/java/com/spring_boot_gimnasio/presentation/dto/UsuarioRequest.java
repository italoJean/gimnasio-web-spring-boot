package com.spring_boot_gimnasio.presentation.dto;

import com.spring_boot_gimnasio.persistence.enums.TipoDocumentoEnum;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequest {

    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private int telefono;
    private TipoDocumentoEnum tipoDocumento;
    private String numeroDocumento;
    private Long tipoUsuarioId;
    private String tipoUsuarioNombre;
}

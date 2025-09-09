package com.spring_boot_gimnasio.service.interfaces;

import com.spring_boot_gimnasio.presentation.dto.UsuarioRequest;
import com.spring_boot_gimnasio.presentation.dto.UsuarioResponse;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface IUsuarioService {

    UsuarioResponse registrarClienteWeb(UsuarioRequest request);

    UsuarioResponse registrarClienteRecepcionista(UsuarioRequest request);

    UsuarioResponse actualizarUsuario(UsuarioRequest request, Long id);

    UsuarioResponse obtenerUsuarioPorId(Long id);

    void eliminarUsuario(Long id);

    List<UsuarioResponse> listarUsuarios();


    UsuarioResponse registrarUsuario(UsuarioRequest request, Authentication authentication);
}

package com.spring_boot_gimnasio.service.interfaces;

import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.presentation.dto.AuthResponse;
import com.spring_boot_gimnasio.presentation.dto.LoginRequest;
import com.spring_boot_gimnasio.presentation.dto.RegisterRequest;

import java.util.Map;

public interface IAuthenticationService {

    public AuthResponse login(LoginRequest request);

    public boolean validateToken(String jwt);

    public Map<String,Object> generateExtraClaims(Usuario usuario);

}

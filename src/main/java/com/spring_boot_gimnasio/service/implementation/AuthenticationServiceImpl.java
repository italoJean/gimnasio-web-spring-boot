package com.spring_boot_gimnasio.service.implementation;

import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import com.spring_boot_gimnasio.presentation.dto.AuthResponse;
import com.spring_boot_gimnasio.presentation.dto.LoginRequest;
import com.spring_boot_gimnasio.presentation.dto.RegisterRequest;
import com.spring_boot_gimnasio.service.exception.NotFoundException;
import com.spring_boot_gimnasio.service.interfaces.IAuthenticationService;
import com.spring_boot_gimnasio.util.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthenticationServiceImpl implements IAuthenticationService {

    @Autowired
    private IUsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Override
    public AuthResponse login(LoginRequest request) {
        // Crea un objeto de autenticación con las credenciales enviadas (email + password).
        // Aquí aún no está autenticado, solo se encapsulan las credenciales.
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                request.getEmail(), request.getPassword()
        );

        // Le pide a Spring Security que autentique al usuario
        // Busca el usuario en tu UserDetailsService
        // Si es correcto, devuelve un Authentication autenticado si es incorrecto lanza excepción BadCredentialsException
        authenticationManager.authenticate(authentication);

        UserDetails userDetails = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado " + request.getEmail()));

        // Genera el JWT firmado con la información del usuario.
        String jwt = jwtService.generateToken(userDetails, generateExtraClaims((Usuario) userDetails));

        return AuthResponse.builder()
                .token(jwt)
                .isSuccess(true)
                .build();
    }

    //	Verifica si el JWT es válido (firma correcta, no expirado)
    @Override
    public boolean validateToken(String jwt) {
        try {
            jwtService.extractUsername(jwt); // si logra extraer el username, el token es válido
            return true;
        } catch (Exception e) {
            System.out.println("error al validar jwt " + e.getMessage());
            return false;
        }
    }

    //Este método crea un Map que contiene información adicional ("extra claims") que se insertará dentro del JWT al generarlo.
    //Agrega datos adicionales al token: id, roles, permisos
    @Override
    public Map<String, Object> generateExtraClaims(Usuario usuario) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("id", usuario.getId());
        extraClaims.put("name", usuario.getUsername());
        //extraClaims.put("role",usuario.getRol().getRol().name());
        //  extraClaims.put("role",usuario.getRol().getNombre());
        extraClaims.put("role", usuario.getRoles());
        extraClaims.put("authorities", usuario.getAuthorities());
        return extraClaims;
    }


}

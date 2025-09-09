package com.spring_boot_gimnasio.presentation.controller;

import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.presentation.dto.AuthResponse;
import com.spring_boot_gimnasio.presentation.dto.LoginRequest;
import com.spring_boot_gimnasio.presentation.dto.RegisterRequest;
import com.spring_boot_gimnasio.service.interfaces.IAuthenticationService;
import com.spring_boot_gimnasio.service.interfaces.IUsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private  IAuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse>login(@Valid @RequestBody LoginRequest loginRequest){
        AuthResponse authResponse=authenticationService.login(loginRequest);
        return ResponseEntity.ok(authResponse);
    }

    @GetMapping("/validate-token")
    public ResponseEntity<Boolean>validate(@RequestParam String token){
        boolean isTokenValid=authenticationService.validateToken(token);
        return ResponseEntity.ok(isTokenValid);
    }

    @GetMapping("/profile")
    public ResponseEntity<Usuario> findMyProfile(){
      //  Usuario user = authenticationService.findLoggedInUser();
       Usuario usuario= (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        System.out.println("el id del usuario  "+usuario.getId());
        System.out.println("el emial es "+usuario.getEmail());
        return ResponseEntity.ok(usuario);
    }

 }

package com.spring_boot_gimnasio.presentation.controller;

import com.spring_boot_gimnasio.presentation.dto.UsuarioRequest;
import com.spring_boot_gimnasio.presentation.dto.UsuarioResponse;
import com.spring_boot_gimnasio.service.interfaces.IUsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
//@CrossOrigin(origins = {"http://localhost:4200"})
public class UsuarioController {

    private final IUsuarioService service;


    @PostMapping("/registro-web")
    public ResponseEntity<UsuarioResponse> registrarUsuario(@RequestBody @Valid UsuarioRequest request){
        return ResponseEntity.ok(service.registrarClienteWeb(request));
    }

    @PostMapping("/registro-recepcionista")
    public ResponseEntity<UsuarioResponse> registrarUsuarioRecepcionista(@RequestBody @Valid UsuarioRequest request) {
        return ResponseEntity.ok(service.registrarClienteRecepcionista(request));
    }


    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuario() {
        return ResponseEntity.ok(service.listarUsuarios());
    }

    @PostMapping("/registrar")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody @Valid UsuarioRequest request, Authentication auth){
        return ResponseEntity.ok(service.registrarUsuario(request, auth));
    }

}

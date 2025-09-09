package com.spring_boot_gimnasio.presentation.controller;

import com.spring_boot_gimnasio.presentation.dto.MenbresiaRequest;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponse;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponseActivas;
import com.spring_boot_gimnasio.service.interfaces.IMenbresiaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/membresias")
public class MenbresiaController {

    private final IMenbresiaService service;

    public MenbresiaController(IMenbresiaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MenbresiaResponse>> findAll(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/activas")
    public ResponseEntity<List<MenbresiaResponseActivas>> findAllActivas(){
        return ResponseEntity.ok(service.listarActivas());
    }

    @PostMapping
    public ResponseEntity<MenbresiaResponse> create( @Valid @RequestBody MenbresiaRequest request, UriComponentsBuilder uriBuilder) {
        MenbresiaResponse creado = service.crear(request);

        URI location = uriBuilder
                .path("/api/v1/menbresias/{id}")
                .buildAndExpand(creado.getId())
                .toUri();

         /* URI location= ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creado.getId())
                .toUri(); */
        return ResponseEntity.created(location).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenbresiaResponse> update(@RequestBody @Valid MenbresiaRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenbresiaResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        System.out.println("se elimino delete");
        service.eliminar(id);
       return ResponseEntity.noContent().build();
    }
}

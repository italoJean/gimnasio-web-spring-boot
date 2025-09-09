package com.spring_boot_gimnasio.presentation.controller;

import com.spring_boot_gimnasio.persistence.entity.Matricula;
import com.spring_boot_gimnasio.presentation.dto.MatriculaRequest;
import com.spring_boot_gimnasio.presentation.dto.MatriculaResponse;
import com.spring_boot_gimnasio.service.interfaces.IMatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

    private final IMatriculaService service;

    @PostMapping
    public ResponseEntity<MatriculaResponse> create(@Valid @RequestBody MatriculaRequest request) {
        MatriculaResponse creado = service.registrarMatricula(request);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<MatriculaResponse>> buscarMatricula(@RequestParam String filtro) {
        List<MatriculaResponse> resultados = service.buscarPorDniONombre(filtro);
        return ResponseEntity.ok(resultados);
    }

    // 🔹 Listar matrículas activas
    @GetMapping("/activas")
    public Page<MatriculaResponse> listarActivas(Pageable pageable) {
        return service.listarMatriculasActivas(pageable);
    }

    // 🔹 Listar matrículas vencidas
    @GetMapping("/vencidas")
    public Page<MatriculaResponse> listarVencidas(Pageable pageable) {
        return service.listarMatriculasVencidas(pageable);
    }

    // 🔹 Listar matrículas por vencer (con parámetro opcional de días)
    @GetMapping("/por-vencer")
    public Page<MatriculaResponse> listarPorVencer(Pageable pageable) {
        return service.listarMatriculasPorVencer( pageable);
    }

    @GetMapping("/filtrar")
    public Page<MatriculaResponse> filtrarMatriculas(
            @RequestParam String estado,
            Pageable pageable) {
        return service.listarMatriculasPorEstado(estado, pageable);
    }

    @GetMapping("/historial")
    public List<MatriculaResponse> historialPorNumeroDocumento(
            @RequestParam String numeroDocumento ){
        return service.listarHistorialMatriculasPorNumeroDocumento(numeroDocumento);
    }

    @GetMapping("/historial/usuario/{usuarioId}")
    public List<MatriculaResponse> historialPorIdUsuario(@PathVariable Long usuarioId){
        return service.listarHistorialMatriculasPorIdUsuario(usuarioId);
    }

    @PutMapping("/actualizar-vencidas")
    public ResponseEntity<String> actualizarVencidas() {
        service.actualizarMatriculasVencidas();
        return ResponseEntity.ok("Matriculas vencidas actualizadas correctamente.");
    }

    @PutMapping("/actualizar-por-vencer")
    public ResponseEntity<String> actualizarPorVencer() {
        service.actualizarMatriculasPorVencer();
        return ResponseEntity.ok("Matriculas por vencer actualizadas correctamente.");
    }

    @PutMapping("/{id}/fecha-fin")
    public ResponseEntity<String> actualizarFechaFin(@PathVariable Long id, @RequestBody MatriculaRequest request) {
        service.actualizarFechaFinMatricula(id, request);
        return ResponseEntity.ok("Fecha de fin actualizada correctamente.");
    }
}

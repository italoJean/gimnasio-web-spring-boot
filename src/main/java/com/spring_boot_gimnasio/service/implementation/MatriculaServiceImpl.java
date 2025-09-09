package com.spring_boot_gimnasio.service.implementation;

import com.spring_boot_gimnasio.persistence.entity.*;
import com.spring_boot_gimnasio.persistence.repository.*;
import com.spring_boot_gimnasio.presentation.dto.MatriculaRequest;
import com.spring_boot_gimnasio.presentation.dto.MatriculaResponse;
import com.spring_boot_gimnasio.service.exception.BusinessException;
import com.spring_boot_gimnasio.service.exception.NotFoundException;
import com.spring_boot_gimnasio.service.interfaces.IAuthenticationService;
import com.spring_boot_gimnasio.service.interfaces.IMatriculaService;
import com.spring_boot_gimnasio.util.mapper.IMatriculaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MatriculaServiceImpl implements IMatriculaService {

    private final IMatriculaRepository matriculaRepository;
    private final ITipoMatriculaRepository tipoMatriculaRepository;
    private final IEstadoMatriculaRepository estadoMatriculaRepository;
    private final IUsuarioRepository usuarioRepository;
    private final IMenbresiaRepository membresiaRepository;
    private final IMatriculaMapper matriculaMapper;

    private final IAuthenticationService authenticationService;

    @Override
    public MatriculaResponse registrarMatricula(MatriculaRequest request) {
        Usuario usuario = obtenerUsuario(request.getUsuarioId());

        /*

        Usuario usu2=authenticationService.getAuthenticatedUser();
        System.out.println("Usuario autenticado: " + usu2.getNombre() + usu2.getId() );
*/


        Menbresia membresia = obtenerMembresia(request.getMembresiaId());
        TipoMatricula tipoMatricula = determinarTipoMatricula(request.getTipoMatriculaId());
        LocalDate fechaInicio = calcularFechaInicio();
        LocalDate fechaFin = calcularFechaFin(request.getUsuarioId(), membresia);
        EstadoMatricula estadoMatricula = estadoMatriculaRepository.findByNombre("PENDIENTE").orElseThrow(
                () -> new NotFoundException("Estado de matrícula no encontrado: PENDIENTE")
        );

        Matricula matricula = Matricula.builder()
                .usuario(usuario)
                .membresia(membresia)
                .tipoMatricula(tipoMatricula)
                .fechaInicio(fechaInicio)
                .fechaFin(fechaFin)
                .estadoMatricula(estadoMatricula)
                .build();

        Matricula guardada = matriculaRepository.save(matricula);
        return matriculaMapper.toResponse(guardada);
    }

    @Override
    public MatriculaResponse obtenerPorId(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró la matrícula con ID: " + id));
        return matriculaMapper.toResponse(matricula);
    }

    @Override
    public MatriculaResponse actualizar(Long id, MatriculaRequest request) {
        return null;
    }

    @Override
    public void cambiarEstadoMatricula(Long id, MatriculaRequest request) {

    }

    @Override
    public MatriculaResponse obtenerMatriculaPorUsuario(Long id) {
        return null;
    }

    @Override
    public List<MatriculaResponse> listar() {
        return matriculaMapper.toResponseList(matriculaRepository.findAll());
    }


    private LocalDate calcularFechaFin(Long usuarioId, Menbresia membresia) {
        Optional<Matricula> ultimaMatricula = matriculaRepository
                .findTopByUsuarioIdAndEstadoMatriculaNombreInOrderByFechaFinDesc(
                        usuarioId, List.of("ACTIVA", "EXPIRADA")
                );

        LocalDate inicio = LocalDate.now();
        if (ultimaMatricula.isPresent() && "ACTIVA".equals(ultimaMatricula.get().getEstadoMatricula().getNombre())) {
            long diasRestantes = ChronoUnit.DAYS.between(LocalDate.now(), ultimaMatricula.get().getFechaFin());
            long duracionTotal = membresia.getDuracionDias() + Math.max(diasRestantes, 0);
            return inicio.plusDays(duracionTotal);
        }
        return inicio.plusDays(membresia.getDuracionDias());
    }


    private LocalDate calcularFechaInicio() {
        return LocalDate.now();
    }

    private TipoMatricula determinarTipoMatricula(Long usuarioId) {
        boolean esRenovacion = matriculaRepository
                .findTopByUsuarioIdAndEstadoMatriculaNombreInOrderByFechaFinDesc(
                        usuarioId, List.of("ACTIVA", "EXPIRADA")
                ).isPresent();
        String tipo = esRenovacion ? "Renovacion" : "Nueva";
        return tipoMatriculaRepository.findByNombre(tipo)
                .orElseThrow(() -> new NotFoundException("Tipo de matrícula no encontrado: " + tipo));
    }


    public Usuario obtenerUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró el usuario con ID: " + id));
    }

    @Override
    public List<MatriculaResponse> buscarPorDniONombre(String filtro) {
        /*return matriculaMapper.toResponseList(
                matriculaRepository.findByUsuarioDniContainingIgnoreCaseOrUsuarioNombreContainingIgnoreCase(filtro,filtro)
        );*/
        return null;
    }

    @Override
    public Menbresia obtenerMembresia(Long id) {
        return membresiaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró la membresía con ID: " + id));
    }

    @Override
    public Page<MatriculaResponse> listarMatriculasActivas(Pageable pageable) {
        return matriculaRepository.findAllByEstadoMatriculaNombre("ACTIVA", pageable)
                .map(matriculaMapper::toResponse);
        //return  matriculaMapper.toResponseList(matriculaRepository.findAllByEstadoMatriculaNombre("ACTIVA"));
    }

    @Override
    public Page<MatriculaResponse> listarMatriculasVencidas(Pageable pageable) {
        /*LocalDateTime hoy=LocalDateTime.now();
        return matriculaRepository.findByFechaFinBefore(hoy,pageable)
                .map(matriculaMapper::toResponse);*/
        return matriculaRepository.findAllByEstadoMatriculaNombre("EXPIRADA", pageable)
                .map(matriculaMapper::toResponse);
        //return matriculaMapper.toResponseList(matriculaRepository.findAllByEstadoMatriculaNombre("EXPIRADA"));
    }

    @Override
    public Page<MatriculaResponse> listarMatriculasPorVencer(Pageable pageable) {
       /* LocalDateTime hoy=LocalDateTime.now();
        LocalDateTime dentroDe3Dias=hoy.plusDays(3);
        return matriculaRepository.findByFechaFinBetween(hoy,dentroDe3Dias,pageable)
                .map(matriculaMapper::toResponse);*/
        return matriculaRepository.findAllByEstadoMatriculaNombre("POR VENCER", pageable)
                .map(matriculaMapper::toResponse);
    }

    @Override
    public Page<MatriculaResponse> listarMatriculasPorEstado(String tipo, Pageable pageable) {
        switch (tipo.toUpperCase()) {
            case "EXPIRADA":
                // matrículas cuyo fin es antes de hoy
                return matriculaRepository.findAllByEstadoMatriculaNombre("EXPIRADA", pageable)
                        .map(matriculaMapper::toResponse);
            case "POR VENCER":
                // matrículas que vencen en los próximos 3 días
                return matriculaRepository.findAllByEstadoMatriculaNombre("POR VENCER", pageable)
                        .map(matriculaMapper::toResponse);

            default: // ACTIVA
                return matriculaRepository.findAllByEstadoMatriculaNombre("ACTIVA", pageable)
                        .map(matriculaMapper::toResponse);
        }
    }

    @Override
    public MatriculaResponse cancelarMatricula(Long id) {
        return null;
    }

    @Override
    public MatriculaResponse verificarEstadoMatricula(Long id) {
        return null;
    }


    @Override
    public void actualizarMatriculasVencidas() {
        LocalDate hoy = LocalDate.now();

        // Buscar el estado "EXPIRADA" en la BD
        EstadoMatricula estadoVencida = estadoMatriculaRepository.findByNombre("EXPIRADA")
                .orElseThrow(() -> new NotFoundException("Estado de matrícula no encontrado: EXPIRADA"));

        // Buscar matrículas con fecha de fin anterior a hoy y estado "ACTIVA"
        List<Matricula> vencidas = matriculaRepository.findByEstadoMatriculaNombreAndFechaFinBefore("ACTIVA", hoy);

        // Actualizar el estado de las matrículas vencidas
        if (vencidas.isEmpty()) {
            System.out.println("No hay matrículas vencidas para actualizar.");
            return;
        }
        System.out.println("Actualizando matrículas vencidas...");
        // Cambiar el estado de las matrículas vencidas a "EXPIRADA"
        vencidas.forEach(m -> m.setEstadoMatricula(estadoVencida));
        matriculaRepository.saveAll(vencidas);
        System.out.println("✅ Matriculas vencidas actualizadas: " + vencidas.size());
    }

    @Override
    public void actualizarMatriculasPorVencer() {
        LocalDate hoy = LocalDate.now();
        LocalDate dentroDe3Dias = hoy.plusDays(3);
        EstadoMatricula estadoPorVencer = estadoMatriculaRepository.findByNombre("POR VENCER")
                .orElseThrow(() -> new NotFoundException("Estado de matrícula no encontrado: POR_VENCER"));
        List<Matricula> porVencer = matriculaRepository.findByEstadoMatriculaNombreAndFechaFinBetween("ACTIVA", hoy, dentroDe3Dias);
        porVencer.forEach(m -> m.setEstadoMatricula(estadoPorVencer));
        matriculaRepository.saveAll(porVencer);
        System.out.println("✅ Matriculas por vencer actualizadas: " + porVencer.size());

    }

    @Override
    public List<MatriculaResponse> listarHistorialMatriculasPorNumeroDocumento(String numeroDocumento) {
        Usuario usuario = usuarioRepository.findByNumeroDocumento(numeroDocumento)
                .orElseThrow(() -> new NotFoundException("No se encontró el usuario con el numeroDocumento: " + numeroDocumento));
        return matriculaMapper.toResponseList(matriculaRepository.findByUsuarioNumeroDocumentoOrderByFechaFinDesc(numeroDocumento));
    }

    @Override
    public List<MatriculaResponse> listarHistorialMatriculasPorIdUsuario(Long usuarioId) {
        // validar si el usuario existe
        usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new NotFoundException("No se encontro el usuario con ID: " + usuarioId));

        List<Matricula> matriculas = matriculaRepository.findByUsuarioIdOrderByFechaFinDesc(usuarioId);
        return matriculaMapper.toResponseList(matriculas);
    }

    @Override
    public void eliminarMatricula(Long id) {

    }

    @Override
    public MatriculaResponse crearMatricula(MatriculaRequest request) {
      /*   Long clienteId;

    if (SecurityUtils.hasRole("CLIENTE")) {
        // El cliente crea su propia matrícula
        clienteId = SecurityUtils.getCurrentUserId();
    } else if (SecurityUtils.hasAnyRole("ADMIN", "RECEPCIONISTA")) {
        // Un empleado crea matrícula para cualquier cliente
        clienteId = request.getClienteId();
    } else {
        throw new AccessDeniedException("No tienes permisos para registrar matrículas");
    }

    Cliente cliente = clienteRepository.findById(clienteId)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

    if (matriculaRepository.existsByClienteIdAndEstado(cliente.getId(), EstadoMatricula.ACTIVA)) {
        throw new BusinessException("El cliente ya tiene una matrícula activa");
    }

    Matricula matricula = mapper.toEntity(request);
    matricula.setCliente(cliente);
    matricula.setEstado(EstadoMatricula.ACTIVA);

    Matricula saved = matriculaRepository.save(matricula);

    historialService.registrarCreacion(saved);

    return mapper.toResponse(saved);*/
        return null;
    }

    @Override
    public MatriculaResponse renovarMatricula(Long id, MatriculaRequest request) {
        return null;
    }

    @Override
    public void actualizarFechaFinMatricula(Long id, MatriculaRequest request) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró la matrícula con ID: " + id));

        // Validar que la fecha de fin sea posterior a la fecha de inicio
        if (request.getFechaFin().isBefore(matricula.getFechaInicio())) {
            throw new BusinessException("La fecha de fin debe ser posterior a la fecha de inicio.");
        }

        // Actualizar la fecha de fin
        matricula.setFechaFin(request.getFechaFin());
        matriculaRepository.save(matricula);
    }
}

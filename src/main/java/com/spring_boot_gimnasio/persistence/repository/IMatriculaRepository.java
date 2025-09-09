package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.Matricula;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface IMatriculaRepository extends JpaRepository<Matricula, Long> {
    Optional<Matricula> findTopByUsuarioIdAndEstadoMatriculaNombreInOrderByFechaFinDesc(Long usuarioId, List<String> nombre);

    List<Matricula> findAllByEstadoMatriculaNombre(String nombre);
    Page<Matricula> findAllByEstadoMatriculaNombre(String nombre, Pageable pageable);

    // lista todas las matriculas activas que ya han vencido
    List<Matricula> findByEstadoMatriculaNombreAndFechaFinBefore(String estado, LocalDate hoy);

    // lista todas las matriculas activas que estan por vencer
    List<Matricula> findByEstadoMatriculaNombreAndFechaFinBetween(String estado,LocalDate desde, LocalDate hasta);

    List<Matricula> findByFechaFinBefore(LocalDate fechaFin);
    Page<Matricula> findByFechaFinBefore(LocalDate fechaFin,Pageable pageable);

    List<Matricula> findByFechaFinBetween(LocalDate desde, LocalDate hasta);
    Page<Matricula> findByFechaFinBetween(LocalDate desde, LocalDate hasta, Pageable pageable);

    List<Matricula> findByUsuarioNumeroDocumentoOrderByFechaFinDesc(String numeroDocumento);

    List<Matricula> findByUsuarioIdOrderByFechaFinDesc(Long usuarioId);
    //List<Matricula> findByUsuarioDniContainingIgnoreCaseOrUsuarioNombreContainingIgnoreCase(String dni, String nombre);




}

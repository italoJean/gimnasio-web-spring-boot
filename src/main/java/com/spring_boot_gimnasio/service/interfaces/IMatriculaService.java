package com.spring_boot_gimnasio.service.interfaces;

import com.spring_boot_gimnasio.persistence.entity.Menbresia;
import com.spring_boot_gimnasio.persistence.entity.TipoMatricula;
import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.presentation.dto.MatriculaRequest;
import com.spring_boot_gimnasio.presentation.dto.MatriculaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IMatriculaService {

   MatriculaResponse registrarMatricula(MatriculaRequest request);

   MatriculaResponse obtenerPorId(Long id);

   List<MatriculaResponse> listar();

   public List<MatriculaResponse> buscarPorDniONombre(String filtro);

   public Menbresia obtenerMembresia(Long id);

   // listar todas las matriculas activas ✅
   Page<MatriculaResponse> listarMatriculasActivas(Pageable pageable);

   // listar todas las matriculas vencidas ✅
   Page<MatriculaResponse> listarMatriculasVencidas(Pageable pageable);

   // listar todas las matriculas por vencer ✅
   Page<MatriculaResponse> listarMatriculasPorVencer(Pageable pageable);

   Page<MatriculaResponse> listarMatriculasPorEstado(String tipo, Pageable pageable);


   // para dar de baja anticipada
   public MatriculaResponse cancelarMatricula(Long id);

   // para saber si esta activa o vencida
   public  MatriculaResponse verificarEstadoMatricula(Long id);

   //modificar matriculas activas que han vencido su membresia y pasarlo a vencidas ✅
   public void actualizarMatriculasVencidas();

   //modificar matriculas activas que estan por vencer y pasarlo a por vencer ✅
   public void actualizarMatriculasPorVencer();

   //para listar historial de matriculas por numero documento del usuario ✅
   public List<MatriculaResponse> listarHistorialMatriculasPorNumeroDocumento(String numeroDocumento);

   // para listar historial de matriculas por su id usuario ✅
   public List<MatriculaResponse> listarHistorialMatriculasPorIdUsuario(Long usuarioId);

   //eliminar una matricula cuando supera las 48 horas y no se ha pagado
   // o cuando se quiere eliminar una matricula que no se ha pagado
   public void eliminarMatricula(Long id);

   //para crear una matricula
   public MatriculaResponse crearMatricula(MatriculaRequest request);

   // para renovar matricula
   public MatriculaResponse renovarMatricula(Long id, MatriculaRequest request);

   // actualizar fecha de fin de una matricula por motivos de salud o accidente ✅
   public void actualizarFechaFinMatricula(Long id, MatriculaRequest request);

   // para actualizar una matricula
   MatriculaResponse actualizar(Long id, MatriculaRequest request);

   // para cambiar el estado de una matricula
   void cambiarEstadoMatricula(Long id, MatriculaRequest request);

   // para obtener una matricula por usuario
   MatriculaResponse obtenerMatriculaPorUsuario(Long id);
/*
    Page<MatriculaResponse> listarMatriculas(FiltroMatricula filtro, Pageable pageable);

    void eliminarMatricula(Long matriculaId);*/



}

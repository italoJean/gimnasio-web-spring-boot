package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.EstadoMatricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IEstadoMatriculaRepository extends JpaRepository<EstadoMatricula,Long> {
    Optional<EstadoMatricula> findByNombre(String  nombre);
}

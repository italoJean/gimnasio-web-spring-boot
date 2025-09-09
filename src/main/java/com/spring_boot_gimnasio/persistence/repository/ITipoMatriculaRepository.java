package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.TipoMatricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ITipoMatriculaRepository extends JpaRepository<TipoMatricula,Long> {

    Optional<TipoMatricula> findByNombre(String nombre);
}

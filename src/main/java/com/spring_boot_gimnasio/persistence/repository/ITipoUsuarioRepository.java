package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.TipoUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ITipoUsuarioRepository extends JpaRepository<TipoUsuario,Long> {

    Optional<TipoUsuario> findByNombre(String nombre);
}

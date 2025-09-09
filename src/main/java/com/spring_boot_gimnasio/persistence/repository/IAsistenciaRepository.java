package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAsistenciaRepository extends JpaRepository<Asistencia, Long> {

}

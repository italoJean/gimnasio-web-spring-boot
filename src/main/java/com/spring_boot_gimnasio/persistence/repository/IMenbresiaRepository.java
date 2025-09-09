package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.Menbresia;
import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMenbresiaRepository extends JpaRepository<Menbresia,Long> {

    List<Menbresia> findAllByEstado(EstadoMenbresiaEnum estado); // This method retrieves all active memberships (where activo is true)
}

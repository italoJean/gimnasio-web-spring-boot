package com.spring_boot_gimnasio.persistence.repository;

import com.spring_boot_gimnasio.persistence.entity.DetalleComprobantePago;
import com.spring_boot_gimnasio.persistence.entity.DetalleComprobantePagoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDetalleComprobantePagoRepository extends JpaRepository<DetalleComprobantePago, DetalleComprobantePagoId> {
}

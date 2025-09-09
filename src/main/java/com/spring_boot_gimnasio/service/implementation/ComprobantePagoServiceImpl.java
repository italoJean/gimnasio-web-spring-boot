package com.spring_boot_gimnasio.service.implementation;

import com.spring_boot_gimnasio.persistence.entity.ComprobantePago;
import com.spring_boot_gimnasio.persistence.entity.Matricula;
import com.spring_boot_gimnasio.persistence.repository.IComprobantePagoRepository;
import com.spring_boot_gimnasio.persistence.repository.IDetalleComprobantePagoRepository;
import com.spring_boot_gimnasio.persistence.repository.IMatriculaRepository;
import com.spring_boot_gimnasio.presentation.dto.SolicitudPagoDTO;
import com.spring_boot_gimnasio.service.exception.NotFoundException;
import com.spring_boot_gimnasio.service.interfaces.IComprobantePagoService;
import com.spring_boot_gimnasio.service.interfaces.IMatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ComprobantePagoServiceImpl implements IComprobantePagoService {

    private final IComprobantePagoRepository pagoRepository;
    private final IMatriculaRepository matriculaRepository;
    private final IDetalleComprobantePagoRepository detalleComprobantePagoRepository;

    @Transactional
    @Override
    public void realizarPago(SolicitudPagoDTO solicitudPagoDTO) {
        Matricula matricula= matriculaRepository.findById(solicitudPagoDTO.getMatriculaId())
                .orElseThrow(() -> new NotFoundException("Matrícula no encontrada"));

        ComprobantePago nuevoPago=new ComprobantePago();
        nuevoPago.setMontoTotal(solicitudPagoDTO.getMonto());
        nuevoPago.setMetodoPago(solicitudPagoDTO.getMetodoPago());
        pagoRepository.save(nuevoPago);

    }
}

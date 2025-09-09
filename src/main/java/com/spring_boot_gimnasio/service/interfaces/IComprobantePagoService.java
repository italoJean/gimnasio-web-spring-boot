package com.spring_boot_gimnasio.service.interfaces;

import com.spring_boot_gimnasio.presentation.dto.SolicitudPagoDTO;

public interface IComprobantePagoService {

    public void realizarPago(SolicitudPagoDTO solicitudPagoDTO);

}

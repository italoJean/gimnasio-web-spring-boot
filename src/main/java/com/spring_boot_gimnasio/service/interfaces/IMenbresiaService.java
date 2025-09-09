package com.spring_boot_gimnasio.service.interfaces;

import com.spring_boot_gimnasio.presentation.dto.MenbresiaRequest;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponse;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponseActivas;

import java.util.List;

public interface IMenbresiaService {

    public List<MenbresiaResponse> listar();

    public MenbresiaResponse obtenerPorId(Long id);

    public MenbresiaResponse crear(MenbresiaRequest request);

    public MenbresiaResponse actualizar(Long id,MenbresiaRequest request);

    public void eliminar(Long id);

    public List<MenbresiaResponseActivas> listarActivas();

}

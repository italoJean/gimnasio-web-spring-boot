package com.spring_boot_gimnasio.service.implementation;

import com.spring_boot_gimnasio.persistence.entity.Menbresia;
import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import com.spring_boot_gimnasio.persistence.repository.IMenbresiaRepository;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaRequest;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponse;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponseActivas;
import com.spring_boot_gimnasio.service.exception.NotFoundException;
import com.spring_boot_gimnasio.service.interfaces.IMenbresiaService;
import com.spring_boot_gimnasio.util.mapper.IMenbresiaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MenbresiaServiceImpl implements IMenbresiaService {

    private final IMenbresiaRepository repository;

    private final IMenbresiaMapper mapper;

    public MenbresiaServiceImpl(IMenbresiaRepository repository, IMenbresiaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<MenbresiaResponse> listar() {
        return mapper.toResponseList(repository.findAll());
    }

    @Transactional(readOnly = true)
    @Override
    public MenbresiaResponse obtenerPorId(Long id) {
        Menbresia entity=repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Menbresia no encontrada con el id "+id));
        return mapper.toResponse(entity);
    }

    @Override
    public MenbresiaResponse crear(MenbresiaRequest request) {
        Menbresia entity=mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public MenbresiaResponse actualizar(Long id, MenbresiaRequest request) {
        Menbresia entity=repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Menbresia no encontrada con el id "+id));
        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
        entity.setDuracionDias(request.getDuracionDias());
        entity.setPrecio(request.getPrecio());
        entity.setEstado(request.getEstado());
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Menbresia no encontrada con el id " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<MenbresiaResponseActivas> listarActivas() {
        return mapper.toResponseListActivas(repository.findAllByEstado(EstadoMenbresiaEnum.ACTIVO));
    }
}

package com.spring_boot_gimnasio.util.mapper;

import com.spring_boot_gimnasio.persistence.entity.Matricula;
import com.spring_boot_gimnasio.presentation.dto.MatriculaRequest;
import com.spring_boot_gimnasio.presentation.dto.MatriculaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMatriculaMapper {

    Matricula toEntity(MatriculaRequest request);

    @Mapping(source = "membresia.nombre",target = "membresia")
    @Mapping(source = "tipoMatricula.nombre",target = "tipoMatricula")
    @Mapping(source = "estadoMatricula.nombre",target = "estadoMatricula")
    @Mapping(source = "usuario.nombre",target = "usuarioNombre")
    @Mapping(source = "usuario.apellido",target = "usuarioApellido")
    @Mapping(source = "usuario.numeroDocumento",target = "usuarioNumeroDocumento")
    MatriculaResponse toResponse(Matricula matricula);

    List<MatriculaResponse> toResponseList(List<Matricula> matriculas);


}

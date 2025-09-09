package com.spring_boot_gimnasio.util.mapper;

import com.spring_boot_gimnasio.persistence.entity.Menbresia;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaRequest;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponse;
import com.spring_boot_gimnasio.presentation.dto.MenbresiaResponseActivas;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMenbresiaMapper {

   // @Mapping(target = "activo",constant = "true")
    @Mapping(target = "estado", constant = "ACTIVO")
    Menbresia toEntity(MenbresiaRequest request);

    MenbresiaResponse toResponse(Menbresia menbresia);

    List<MenbresiaResponse> toResponseList(List<Menbresia> menbresias);

    List<MenbresiaResponseActivas> toResponseListActivas(List<Menbresia> menbresias);
}

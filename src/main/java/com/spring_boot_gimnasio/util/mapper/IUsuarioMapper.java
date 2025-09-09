package com.spring_boot_gimnasio.util.mapper;

import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.presentation.dto.UsuarioRequest;
import com.spring_boot_gimnasio.presentation.dto.UsuarioResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IUsuarioMapper {

    Usuario toEntity(UsuarioRequest request);
    UsuarioResponse toDTO(Usuario usuario);
    List<UsuarioResponse> toDTOList(List<Usuario> usuarios);
}

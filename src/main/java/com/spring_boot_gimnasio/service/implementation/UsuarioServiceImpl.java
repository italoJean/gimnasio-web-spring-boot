package com.spring_boot_gimnasio.service.implementation;

import com.spring_boot_gimnasio.persistence.entity.TipoUsuario;
import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.persistence.enums.RolEnum;
import com.spring_boot_gimnasio.persistence.repository.ITipoUsuarioRepository;
import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import com.spring_boot_gimnasio.presentation.dto.UsuarioRequest;
import com.spring_boot_gimnasio.presentation.dto.UsuarioResponse;
import com.spring_boot_gimnasio.service.exception.BusinessException;
import com.spring_boot_gimnasio.service.exception.NotFoundException;
import com.spring_boot_gimnasio.service.interfaces.IUsuarioService;
import com.spring_boot_gimnasio.util.mapper.IUsuarioMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements IUsuarioService {

    private final IUsuarioRepository usuarioRepository;

    private final ITipoUsuarioRepository tipoUsuarioRepository;

    private final IUsuarioMapper usuarioMapper;

    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponse registrarUsuario(UsuarioRequest request, Authentication authentication) {
        validarDatosUnicos(request);
        Usuario usuario=usuarioMapper.toEntity(request);
        String rolAuth=authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        TipoUsuario tipoUsuario;

        switch (rolAuth) {
            case "ROLE_ADMIN":
                tipoUsuario = tipoUsuarioRepository.findByNombre(request.getTipoUsuarioNombre())
                        .orElseThrow(() -> new NotFoundException("Rol no encontrado: ADMIN"));
                usuario.setPassword(passwordEncoder.encode("123456"));

                break;
            case "ROLE_RECEPCIONISTA":
                tipoUsuario = tipoUsuarioRepository.findByNombre("CLIENTE")
                        .orElseThrow(() -> new NotFoundException("Rol no encontrado: RECEPCIONISTA"));
                usuario.setPassword(passwordEncoder.encode("123456"));
                break;
            case "ROLE_USUARIO":
                tipoUsuario = tipoUsuarioRepository.findByNombre("CLIENTE")
                        .orElseThrow(() -> new NotFoundException("Rol no encontrado: RECEPCIONISTA"));
                usuario.setPassword(passwordEncoder.encode(request.getPassword()));
                break;
            default:
                throw new BusinessException("Rol no permitido: " + rolAuth);
        }

        usuario.setTipoUsuario(tipoUsuario);
        usuario.setTelefono(request.getTelefono());
        usuario.setActivo(true);
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setTipoDocumento(request.getTipoDocumento());
     //   usuario.setRoles(Set.of(R));
        Usuario guardado=usuarioRepository.save(usuario);
        return usuarioMapper.toDTO(guardado);
    }

    private UsuarioResponse registrarUsuarioConTipo(UsuarioRequest request, String tipoUsuario) {
        validarDatosUnicos(request);
        Usuario usuario=usuarioMapper.toEntity(request);
        usuario.setPassword(request.getPassword() !=null ? request.getPassword() : "123456" );
        usuario.setActivo(true);
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setTelefono(request.getTelefono());
        usuario.setTipoDocumento(request.getTipoDocumento());
        usuario.setTipoUsuario(tipoUsuarioRepository.findByNombre(tipoUsuario)
                .orElseThrow(() -> new NotFoundException("Tipo de usuario no encontrado: " + tipoUsuario)));
        Usuario guardado=usuarioRepository.save(usuario);
    return usuarioMapper.toDTO(guardado);
    }

    @Override
    public UsuarioResponse registrarClienteWeb(UsuarioRequest request) {
        // Autoregistro via web
        return  registrarUsuarioConTipo(request, "CLIENTE");
    }

    @Override
    public UsuarioResponse registrarClienteRecepcionista(UsuarioRequest request) {
        // Registro por recepcionista
        return  registrarUsuarioConTipo(request, "CLIENTE");
    }

    @Override
    public UsuarioResponse actualizarUsuario(UsuarioRequest request, Long id) {
        return null;
    }

    @Override
    public UsuarioResponse obtenerUsuarioPorId(Long id) {
        Usuario entity=usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado con ID: " + id));
        return usuarioMapper.toDTO(entity);
    }

    @Override
    public void eliminarUsuario(Long id) {
        Usuario usuario=usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado con ID: " + id));
        usuario.setActivo(false); //baja lógica
        usuarioRepository.save(usuario);
    }

    @Override
    public List<UsuarioResponse> listarUsuarios() {
       return  usuarioMapper.toDTOList(usuarioRepository.findAll());
    }



    private void validarDatosUnicos(UsuarioRequest request){
        usuarioRepository.findByEmail(request.getEmail())
                .ifPresent(usuario ->{
                    throw new BusinessException("El email ya está en uso: " + request.getEmail());
                });
        usuarioRepository.findByNumeroDocumento(request.getNumeroDocumento())
                .ifPresent(usuario -> {
                    throw new BusinessException("El número de documento ya está en uso: " + request.getNumeroDocumento());
                });
    }
}

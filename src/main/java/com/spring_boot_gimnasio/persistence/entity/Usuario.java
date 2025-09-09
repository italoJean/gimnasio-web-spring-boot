package com.spring_boot_gimnasio.persistence.entity;

import com.spring_boot_gimnasio.persistence.enums.TipoDocumentoEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false,name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "tipo_usuario_id", nullable = false)
    private TipoUsuario tipoUsuario;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento_id",nullable = false)
    private TipoDocumentoEnum tipoDocumento;

    @Column(name = "numero_documento", nullable = false, unique = true)
    private String numeroDocumento;

    @Column(nullable = false)
    private boolean activo;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    private int telefono;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
   // @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "usuario_rol",
            joinColumns = @JoinColumn(name = "id_usuario"),
            inverseJoinColumns = @JoinColumn(name = "id_rol")
    )
    private Set<Rol> roles = new HashSet<>();

    @Override
    // Devuelve una colección de autoridades (roles y permisos) del usuario.
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Set<GrantedAuthority> -> Estructura para guardar todas las autoridades del usuario autenticado.
        Set<GrantedAuthority> authorities=new HashSet<>();

        for (Rol rol: roles){
            // Agregar permisos del rol
            if (rol.getPermisosList() != null){
                rol.getPermisosList().forEach(permiso ->
                        // SimpleGrantedAuthority -> Interfaz que representa una autoridad (rol o permiso).
                        authorities.add(new SimpleGrantedAuthority(permiso.getName()))
                );
            }

            // Agregar nombre del rol
            authorities.add(new SimpleGrantedAuthority("ROLE_"+rol.getNombre().name().toUpperCase()));
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

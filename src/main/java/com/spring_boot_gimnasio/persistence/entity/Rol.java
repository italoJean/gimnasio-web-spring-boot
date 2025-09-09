package com.spring_boot_gimnasio.persistence.entity;

import com.spring_boot_gimnasio.persistence.enums.RolEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "roles")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre",nullable = false,unique = true)
    @Enumerated(EnumType.STRING)
    private RolEnum nombre;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
   // @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "rol_permiso", joinColumns = @JoinColumn(name = "rol_id"), inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private Set<Permiso> permisosList= new HashSet<>();
}

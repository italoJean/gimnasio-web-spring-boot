package com.spring_boot_gimnasio;

import com.spring_boot_gimnasio.persistence.entity.*;
import com.spring_boot_gimnasio.persistence.enums.EstadoMenbresiaEnum;
import com.spring_boot_gimnasio.persistence.enums.RolEnum;
import com.spring_boot_gimnasio.persistence.enums.TipoDocumentoEnum;
import com.spring_boot_gimnasio.persistence.repository.IMenbresiaRepository;
import com.spring_boot_gimnasio.persistence.repository.ITipoUsuarioRepository;
import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@SpringBootApplication
public class GimnasioWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(GimnasioWebApplication.class, args);
	}

	@Bean
	CommandLineRunner init(PasswordEncoder passwordEncoder, IMenbresiaRepository repository, IUsuarioRepository usuarioRepository, ITipoUsuarioRepository tipoUsuarioRepository ) {
		return args -> {

			// crear permisos
			Permiso createPermiso=Permiso.builder()
					.name("CREATE")
					.build();

			Permiso readPermiso=Permiso.builder()
					.name("READ")
					.build();

			Permiso updatePermiso=Permiso.builder()
					.name("UPDATE")
					.build();

			Permiso deletePermiso=Permiso.builder()
					.name("DELETE")
					.build();

			Permiso refactorPermiso=Permiso.builder()
					.name("REFACTOR")
					.build();

			// crear roles
			Rol rolAdmin=Rol.builder()
					.nombre(RolEnum.ADMIN)
					.permisosList(Set.of(createPermiso, readPermiso, updatePermiso, deletePermiso, refactorPermiso))
					.build();

			Rol rolUser=Rol.builder()
					.nombre(RolEnum.USUARIO)
					.permisosList(Set.of(createPermiso, readPermiso))
					.build();

			Rol rolInvitado=Rol.builder()
					.nombre(RolEnum.INVITADO)
					.permisosList(Set.of(readPermiso))
					.build();

			Rol rolRecepcionista=Rol.builder()
					.nombre(RolEnum.RECEPCIONISTA)
					.permisosList(Set.of(createPermiso, readPermiso, updatePermiso))
					.build();

			Rol rolDeveloper=Rol.builder()
					.nombre(RolEnum.DEVELOPER)
					.permisosList(Set.of(createPermiso, readPermiso, updatePermiso, deletePermiso, refactorPermiso))
					.build();

			Menbresia standar=Menbresia.builder()
					.nombre("STANDAR")
					.descripcion("Camerinos y duchas,Clases grupales,Acceso a instalaciones")
					.duracionDias(30)
					.precio(80.00)
					.estado(EstadoMenbresiaEnum.ACTIVO)
					.build();

			Menbresia vip=Menbresia.builder()
					.nombre("PREMIUM")
					.descripcion("Servicio de nutrición, Acceso a eventos especiales")
					.duracionDias(40)
					.precio(100.00)
					.estado(EstadoMenbresiaEnum.INACTIVO)
					.build();

			Menbresia black=Menbresia.builder()
					.nombre("BLACK")
					.descripcion("Prioridad en reservas, Beneficios exclusivos, Entrenadores personales gratuitos\n")
					.duracionDias(45)
					.precio(140.00)
					.estado(EstadoMenbresiaEnum.ACTIVO)
					.build();

			repository.saveAll(List.of(standar,vip,black));


			//TIPO USUARIO
			TipoUsuario tipoCliente=TipoUsuario.builder()
					.nombre("CLIENTE")
					.build();

			TipoUsuario tipoEmpleado=TipoUsuario.builder()
					.nombre("EMPLEADO")
					.build();

			TipoUsuario tipoAdmin=TipoUsuario.builder()
					.nombre("ADMIN")
					.build();

			tipoUsuarioRepository.saveAll(List.of(tipoCliente,tipoEmpleado));

			//USUARIO
			Usuario usuario1=Usuario.builder()
					.email("italocarlos032@gmail.com")
					.password(passwordEncoder.encode("123456789"))
					.activo(true)
					.fechaRegistro(LocalDateTime.now())
					.nombre("italo jeampierre")
					.apellido("carlos roque")
					.telefono(970818053)
					.tipoUsuario(tipoCliente)
					.tipoDocumento(TipoDocumentoEnum.DNI)
					.roles(Set.of(rolInvitado))
					.numeroDocumento("70757085")
					.build();
			usuarioRepository.save(usuario1);
		};
	}
}
